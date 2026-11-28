package com.gamehubpro.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.Locale;

public final class MainActivity extends Activity {
    private static final int BACKGROUND = 0xFF0D1220;
    private static final int SURFACE = 0xFF171F32;
    private static final int SURFACE_ALT = 0xFF202B43;
    private static final int TEXT = 0xFFF2F4FA;
    private static final int MUTED = 0xFFACB6CA;
    private static final int ACCENT = 0xFF9A6BE8;
    private static final int WARNING = 0xFFFFC66D;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(buildScreen());
    }

    private View buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BACKGROUND);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(page);

        TextView eyebrow = text("GAMEHUB PRO  /  ANDROID", 12, ACCENT, true);
        page.addView(eyebrow);

        TextView title = text("Your PC space.", 30, TEXT, true);
        LinearLayout.LayoutParams titleParams = params();
        titleParams.topMargin = dp(8);
        page.addView(title, titleParams);

        TextView subtitle = text(
                "Version 1.0.0 Pre-Alpha\nA foundation build for Android device detection and the upcoming PC environment.",
                14, MUTED, false);
        LinearLayout.LayoutParams subtitleParams = params();
        subtitleParams.topMargin = dp(8);
        page.addView(subtitle, subtitleParams);

        TextView buildTag = text("PRE-ALPHA  •  BACKEND NOT CONNECTED", 11, WARNING, true);
        LinearLayout.LayoutParams tagParams = params();
        tagParams.topMargin = dp(18);
        page.addView(buildTag, tagParams);

        page.addView(sectionTitle("Device report"));
        page.addView(deviceCard());

        page.addView(sectionTitle("Environment targets"));
        page.addView(featureCard("Linux ARM64", "Full Linux guest with a graphical desktop", "PLANNED"));
        page.addView(featureCard("Linux x86-64", "x86-64 guest through CPU emulation where practical", "PLANNED"));
        page.addView(featureCard("Windows ARM64", "Separate Windows guest environment", "PLANNED"));
        page.addView(featureCard("Windows x86-64", "Separate Windows guest environment", "PLANNED"));

        page.addView(sectionTitle("PC gaming services"));
        page.addView(featureCard(
                "Epic Games integration",
                "Epic account sign-in, library sync, downloads and launch are not connected in this build. Official Epic Games Launcher compatibility is a separate Windows-runtime target.",
                "PLANNED"));
        page.addView(featureCard(
                "Steam and other libraries",
                "Library ownership, installation state and compatibility will be tracked separately.",
                "PLANNED"));

        page.addView(sectionTitle("Desktop and connectivity"));
        page.addView(featureCard("Desktop Mode", "Windowed guest desktop, scaling and taskbar", "PLANNED"));
        page.addView(featureCard("Touch + keyboard + mouse", "Touch interaction and supported physical or Bluetooth input", "PLANNED"));
        page.addView(featureCard("Shared folders", "Permission-controlled Android ↔ guest file access", "PLANNED"));
        page.addView(featureCard("Runtime Center", "Backend and runtime installation, versioning and diagnostics", "PLANNED"));

        TextView footer = text(
                "This build does not boot a guest operating system yet. Device information is reported from Android APIs; virtualization and GPU-driver compatibility have not been validated.",
                12, MUTED, false);
        LinearLayout.LayoutParams footerParams = params();
        footerParams.topMargin = dp(20);
        page.addView(footer, footerParams);

        return scroll;
    }

    private View deviceCard() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16), dp(16), dp(16), dp(16));
        card.setBackground(background(SURFACE, 16));

        String model = safe(Build.MANUFACTURER) + " " + safe(Build.MODEL);
        String androidVersion = Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")";
        String abis = Build.SUPPORTED_ABIS == null ? "Unknown" : TextUtils.join(", ", Build.SUPPORTED_ABIS);
        String hostArch = containsAbi("arm64-v8a") ? "ARM64" : (containsAbi("x86_64") ? "x86-64" : "Other / unknown");
        String memory = readTotalMemory();
        String gl = readGlEsVersion();
        boolean hasVulkanFeature =
                getPackageManager().hasSystemFeature("android.hardware.vulkan.level")
                || getPackageManager().hasSystemFeature("android.hardware.vulkan.version");

        addReportRow(card, "Device", model);
        addReportRow(card, "Android", androidVersion);
        addReportRow(card, "Host ABI", hostArch);
        addReportRow(card, "Supported ABIs", abis);
        addReportRow(card, "Total RAM", memory);
        addReportRow(card, "OpenGL ES requirement", gl);
        addReportRow(card, "Vulkan feature advertised", hasVulkanFeature ? "Yes (feature flag only)" : "Not advertised");
        addReportRow(card, "GPU renderer", "Not queried in this build");
        addReportRow(card, "Hardware virtualization", "Not probed");
        addReportRow(card, "Guest boot test", "Not available");
        return card;
    }

    private void addReportRow(LinearLayout parent, String label, String value) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(0, dp(5), 0, dp(8));

        TextView key = text(label.toUpperCase(Locale.ROOT), 10, MUTED, true);
        TextView val = text(value, 14, TEXT, false);
        LinearLayout.LayoutParams valueParams = params();
        valueParams.topMargin = dp(2);
        row.addView(key);
        row.addView(val, valueParams);
        parent.addView(row);
    }

    private View featureCard(String title, String detail, String state) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(15), dp(13), dp(15), dp(13));
        card.setBackground(background(SURFACE, 14));

        LinearLayout.LayoutParams cardParams = params();
        cardParams.topMargin = dp(8);

        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);

        TextView name = text(title, 15, TEXT, true);
        top.addView(name, new LinearLayout.LayoutParams(0, -2, 1));

        TextView badge = text(state, 10, WARNING, true);
        top.addView(badge);
        card.addView(top);

        TextView description = text(detail, 12, MUTED, false);
        LinearLayout.LayoutParams detailParams = params();
        detailParams.topMargin = dp(6);
        card.addView(description, detailParams);

        card.setContentDescription(title + ". " + detail + ". Status: " + state);
        card.setClickable(false);
        card.setFocusable(false);
        card.setBackground(background(SURFACE_ALT, 14));
        card.setElevation(dp(1));
        card.setLayoutParams(cardParams);
        return card;
    }

    private View sectionTitle(String value) {
        TextView label = text(value, 18, TEXT, true);
        LinearLayout.LayoutParams sectionParams = params();
        sectionParams.topMargin = dp(24);
        sectionParams.bottomMargin = dp(8);
        label.setLayoutParams(sectionParams);
        return label;
    }

    private TextView text(String value, int sp, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(sp);
        view.setTextColor(color);
        view.setGravity(Gravity.START);
        if (bold) {
            view.setTypeface(view.getTypeface(), android.graphics.Typeface.BOLD);
        }
        return view;
    }

    private android.graphics.drawable.GradientDrawable background(int color, int radiusDp) {
        android.graphics.drawable.GradientDrawable drawable = new android.graphics.drawable.GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radiusDp));
        return drawable;
    }

    private LinearLayout.LayoutParams params() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private boolean containsAbi(String target) {
        if (Build.SUPPORTED_ABIS == null) {
            return false;
        }
        for (String abi : Build.SUPPORTED_ABIS) {
            if (target.equals(abi)) {
                return true;
            }
        }
        return false;
    }

    private String readTotalMemory() {
        Object service = getSystemService(Context.ACTIVITY_SERVICE);
        if (!(service instanceof ActivityManager)) {
            return "Unavailable";
        }
        ActivityManager.MemoryInfo info = new ActivityManager.MemoryInfo();
        ((ActivityManager) service).getMemoryInfo(info);
        if (info.totalMem <= 0) {
            return "Unavailable";
        }
        return String.format(Locale.US, "%.1f GB", info.totalMem / 1073741824.0);
    }

    private String readGlEsVersion() {
        Object service = getSystemService(Context.ACTIVITY_SERVICE);
        if (!(service instanceof ActivityManager)) {
            return "Unavailable";
        }
        ConfigurationInfo info = ((ActivityManager) service).getDeviceConfigurationInfo();
        if (info == null || info.getGlEsVersion() == null) {
            return "Unknown";
        }
        return info.getGlEsVersion();
    }

    private String safe(String value) {
        return value == null || value.trim().isEmpty() ? "Unknown" : value.trim();
    }
}
