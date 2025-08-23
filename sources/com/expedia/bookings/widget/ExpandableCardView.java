package com.expedia.bookings.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.interfaces.ToolbarListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public abstract class ExpandableCardView extends FrameLayout implements View.OnFocusChangeListener, View.OnClickListener, View.OnTouchListener {
    public List<IExpandedListener> expandedListeners;
    private boolean isExpanded;
    private EditText mCurrentEditText;
    public ToolbarListener mToolbarListener;

    public interface IExpandedListener {
        void collapsed(ExpandableCardView expandableCardView);

        void expanded(ExpandableCardView expandableCardView);
    }

    public ExpandableCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.expandedListeners = new ArrayList();
        setOnClickListener(this);
        setOnTouchListener(this);
        setBackgroundResource(C10001R.drawable.card_background);
    }

    public void addExpandedListener(IExpandedListener iExpandedListener) {
        this.expandedListeners.add(iExpandedListener);
    }

    public abstract String getActionBarTitle();

    public abstract String getMenuButtonTitle();

    public abstract boolean getMenuDoneButtonFocus();

    public abstract boolean isComplete();

    public boolean isExpanded() {
        return this.isExpanded;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.isExpanded) {
            return;
        }
        setExpanded(true);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        this.mCurrentEditText = (EditText) view;
        ToolbarListener toolbarListener = this.mToolbarListener;
        if (toolbarListener != null) {
            toolbarListener.showRightActionButton(true);
            this.mToolbarListener.setCurrentViewFocus(this.mCurrentEditText);
        }
    }

    public abstract void onLogin();

    public abstract void onLogout();

    public abstract void onMenuButtonPressed();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.isExpanded;
    }

    public void setExpanded(boolean z14) {
        setExpanded(z14, true);
    }

    public void setToolbarListener(ToolbarListener toolbarListener) {
        this.mToolbarListener = toolbarListener;
    }

    public void setExpanded(boolean z14, boolean z15) {
        ToolbarListener toolbarListener;
        if (this.isExpanded == z14) {
            return;
        }
        this.isExpanded = z14;
        for (IExpandedListener iExpandedListener : this.expandedListeners) {
            if (z14) {
                iExpandedListener.expanded(this);
            } else {
                iExpandedListener.collapsed(this);
            }
        }
        if (z15 && (toolbarListener = this.mToolbarListener) != null) {
            if (!z14) {
                toolbarListener.onWidgetClosed();
            } else {
                toolbarListener.onWidgetExpanded(this);
                this.mToolbarListener.showRightActionButton(false);
            }
        }
    }
}
