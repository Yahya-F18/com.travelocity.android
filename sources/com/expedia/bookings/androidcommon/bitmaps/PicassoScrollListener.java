package com.expedia.bookings.androidcommon.bitmaps;

import android.content.Context;
import android.widget.AbsListView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;

/* loaded from: classes3.dex */
public class PicassoScrollListener extends RecyclerView.AbstractC4683u implements AbsListView.OnScrollListener {
    private PicassoHelper mHelper;
    private String mTag;

    public PicassoScrollListener(Context context, String str) {
        this.mHelper = new PicassoHelper.Builder(context).build();
        this.mTag = str;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i14) {
        if (i14 == 0 || i14 == 1) {
            this.mHelper.resume(this.mTag);
        } else {
            this.mHelper.pause(this.mTag);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
    public void onScrollStateChanged(RecyclerView recyclerView, int i14) {
        if (i14 != 0 && i14 != 1) {
            this.mHelper.pause(this.mTag);
        } else {
            this.mHelper.resume(this.mTag);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
    public void onScrolled(RecyclerView recyclerView, int i14, int i15) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i14, int i15, int i16) {
    }
}
