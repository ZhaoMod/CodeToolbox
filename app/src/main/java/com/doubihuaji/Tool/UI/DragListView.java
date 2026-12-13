package com.doubihuaji.Tool.UI;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ListView;
import com.doubihuaji.Tool.util.HandlerMessage;

/* loaded from: classes.dex */
public class DragListView extends ListView {
    private ImageView dragImageView;
    private int dragPosition;
    private int dragViewId;
    private int offsetScreenTop;
    private int offsetViewTop;
    private int srcY;
    private WindowManager windowManager;
    private WindowManager.LayoutParams windowParams;

    public DragListView(Context context) {
        super(context);
    }

    public DragListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setDragViewId(int i) {
        this.dragViewId = i;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    @SuppressWarnings("deprecation")
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int rawY = (int) motionEvent.getRawY();
            int pointToPosition = pointToPosition(x, y);
            this.dragPosition = pointToPosition;
            if (pointToPosition == -1) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            ViewGroup viewGroup = (ViewGroup) getChildAt(pointToPosition - getFirstVisiblePosition());
            this.offsetScreenTop = rawY - y;
            this.offsetViewTop = y - viewGroup.getTop();
            View findViewById = viewGroup.findViewById(this.dragViewId);
            if (findViewById != null && x > findViewById.getLeft()) {
                viewGroup.setDrawingCacheEnabled(true);
                Bitmap createBitmap = Bitmap.createBitmap(viewGroup.getDrawingCache());
                viewGroup.setDrawingCacheEnabled(false);
                startDrag(createBitmap, y);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.dragImageView != null) {
            int y = (int) motionEvent.getY();
            switch (motionEvent.getAction()) {
                case 0:
                    this.srcY = y;
                    return true;
                case HandlerMessage.ToastShow /* 1 */:
                    stopDrag();
                    getChildAt(this.dragPosition - getFirstVisiblePosition()).setVisibility(0);
                    return true;
                case 2:
                    onDrag(y);
                    getChildAt(this.dragPosition - getFirstVisiblePosition()).setVisibility(4);
                    return true;
                default:
                    return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    private void startDrag(Bitmap bitmap, int i) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.windowParams = layoutParams;
        layoutParams.gravity = 48;
        this.windowParams.x = 0;
        this.windowParams.y = (i - this.offsetViewTop) + this.offsetScreenTop;
        ((ViewGroup.LayoutParams) this.windowParams).width = -2;
        ((ViewGroup.LayoutParams) this.windowParams).height = -2;
        this.windowParams.flags = 408;
        this.windowParams.windowAnimations = 0;
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(bitmap);
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.windowManager = windowManager;
        windowManager.addView(imageView, this.windowParams);
        this.dragImageView = imageView;
    }

    private void onDrag(int i) {
        int i2 = i - this.offsetViewTop;
        if (this.dragImageView != null && i2 >= 0 && i2 <= getChildAt(getChildCount() - 1).getTop()) {
            this.windowParams.alpha = 0.8f;
            this.windowParams.y = (i - this.offsetViewTop) + this.offsetScreenTop;
            this.windowManager.updateViewLayout(this.dragImageView, this.windowParams);
        }
        onChange(i);
        scrollListView(i);
    }

    private void scrollListView(int i) {
        View childAt = getChildAt(this.dragPosition - getFirstVisiblePosition());
        int i2 = this.srcY - i;
        if (i < getHeight() / 3 && i < this.srcY) {
            setSelectionFromTop(this.dragPosition, i2 + childAt.getTop());
        } else if (i > (getHeight() / 3) * 2 && i > this.srcY) {
            setSelectionFromTop(this.dragPosition, i2 + childAt.getTop());
        }
        this.srcY = i;
    }

    private void onChange(int i) {
        int pointToPosition = pointToPosition(0, i);
        if (pointToPosition == -1) {
            pointToPosition = this.dragPosition;
        }
        if (this.dragPosition != pointToPosition) {
            ((DragAdapter) getAdapter()).change(this.dragPosition, pointToPosition);
            swich(this.dragPosition, pointToPosition);
        }
        this.dragPosition = pointToPosition;
    }

    private void swich(int i, int i2) {
        getChildAt(i - getFirstVisiblePosition()).setVisibility(0);
        getChildAt(i2 - getFirstVisiblePosition()).setVisibility(4);
    }

    public void stopDrag() {
        ImageView imageView = this.dragImageView;
        if (imageView != null) {
            this.windowManager.removeView(imageView);
            this.dragImageView = null;
        }
    }
}
