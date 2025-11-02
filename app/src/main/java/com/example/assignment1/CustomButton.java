package com.example.assignment1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;

import com.google.android.material.button.MaterialButton;

public class CustomButton extends MaterialButton {

    String defaultText;

    public CustomButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        defaultText = getText().toString();

        setCornerRadius(24);
        setPadding(16, 16, 16, 16);
        setTextColor(Color.WHITE);
        setBackgroundColor(Color.parseColor("maroon"));
        setRippleColor(ColorStateList.valueOf(Color.parseColor("gray")));
    }

    @Override
    public void setOnClickListener(OnClickListener listener) {
        super.setOnClickListener(v -> {
            setText("Loading...");
            listener.onClick(v);
            setEnabled(false);
        });
    }

    public void reset(){
        setText(defaultText);
        setEnabled(true);
    }

    // resets button when it becomes visible again (i.e. if back button is pressed)
    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == VISIBLE) {
            reset();
        }
    }

    @Override
    public void setText(CharSequence text, BufferType type) {
        super.setText(text, type);

        // allow dynamic updating of button text
        if (!"Loading...".contentEquals(text)) {
            defaultText = text.toString();
            setEnabled(true);
        }
    }

}
