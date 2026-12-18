package com.example.whackamole;

import android.widget.ImageView;

// Keeps one hole's image in sync with the mole's visibility.
public class Mole {
    private int index;
    private ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
        if (imageView != null) {
            imageView.setImageResource(visible ? R.drawable.img_with_mole : R.drawable.img_without_mole);
        }
    }
}
