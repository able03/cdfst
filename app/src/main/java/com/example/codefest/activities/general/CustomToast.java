package com.example.codefest.activities.general;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.codefest.R;

public class CustomToast {

    public static void showSuccess(Context context, String message) {
        show(context, "Success", message, R.drawable.bg_toast_success, "\u2713");
    }

    public static void showError(Context context, String message) {
        show(context, "Error", message, R.drawable.bg_toast_error, "\u2717");
    }

    public static void showInfo(Context context, String message) {
        show(context, "Info", message, R.drawable.bg_toast_info, "i");
    }

    public static void showWarning(Context context, String message) {
        show(context, "Warning", message, R.drawable.bg_toast_warning, "!");
    }

    private static void show(Context context, String title, String message, int bgDrawable, String icon) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View layout = inflater.inflate(R.layout.custom_toast, null);

        FrameLayout flIconContainer = layout.findViewById(R.id.flIconContainer);
        TextView tvIcon = layout.findViewById(R.id.tvIcon);
        TextView tvTitle = layout.findViewById(R.id.tvTitle);
        TextView tvMessage = layout.findViewById(R.id.tvMessage);

        flIconContainer.setBackgroundResource(bgDrawable);
        tvIcon.setText(icon);
        tvTitle.setText(title);
        tvMessage.setText(message);

        Toast toast = new Toast(context);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(layout);
        toast.show();
    }
}
