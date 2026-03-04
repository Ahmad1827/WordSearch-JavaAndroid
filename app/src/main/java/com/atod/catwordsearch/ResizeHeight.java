package com.atod.catwordsearch;


import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

public class ResizeHeight extends Animation {
    private int mHeight;
    private int mStartHeight;
    private View mView;

    public ResizeHeight(View view, int height) {
        mView = view;
        mHeight = height;
        mStartHeight = view.getWidth();
    }

    @Override
    protected void applyTransformation(float interpolatedTime, Transformation t) {
        int newHeight = mView.getHeight() + (int) ((mHeight -  mView.getHeight()) * interpolatedTime);

        mView.getLayoutParams().height = newHeight;
        mView.requestLayout();
    }

    @Override
    public void initialize(int width, int height, int parentWidth, int parentHeight) {
        super.initialize(width, height, parentWidth, parentHeight);
    }

    @Override
    public boolean willChangeBounds() {
        return true;
    }
}
