package com.expedia.bookings.androidcommon.recycler;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expediagroup.egds.tokens.C18515R;

/* loaded from: classes3.dex */
public class RecyclerDividerDecoration extends RecyclerView.AbstractC4677o {
    private int mBottom;
    private int mFooter;
    private int mHeader;
    private int mLeft;
    private Paint mPaint;
    private int mRight;
    private int mTop;
    private boolean shouldDrawDivider;

    public RecyclerDividerDecoration() {
        this.mPaint = new Paint();
        this.shouldDrawDivider = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0) {
        rect.top = this.mTop;
        rect.bottom = this.mBottom;
        rect.right = this.mRight;
        rect.left = this.mLeft;
        if (recyclerView.getChildAdapterPosition(view) == 0) {
            rect.top = this.mHeader;
        } else if (recyclerView.getChildAdapterPosition(view) == recyclerView.getAdapter().getItemCount() - 1) {
            rect.bottom = this.mFooter;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0) {
        if (this.shouldDrawDivider) {
            int paddingLeft = recyclerView.getPaddingLeft();
            int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = recyclerView.getChildAt(i14);
                float bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4679q) childAt.getLayoutParams())).bottomMargin + this.mBottom;
                canvas.drawLine(paddingLeft, bottom, width, bottom, this.mPaint);
            }
        }
    }

    public RecyclerDividerDecoration(Context context, int i14, int i15, int i16, int i17, int i18, int i19, boolean z14) {
        this.mPaint = new Paint();
        this.shouldDrawDivider = false;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(1.0f);
        this.mPaint.setColor(context.getResources().getColor(C18515R.color.neutral__400));
        this.shouldDrawDivider = z14;
        int i24 = ((int) context.getResources().getDisplayMetrics().density) * i15;
        int i25 = ((int) context.getResources().getDisplayMetrics().density) * i17;
        int i26 = ((int) context.getResources().getDisplayMetrics().density) * i16;
        int i27 = ((int) context.getResources().getDisplayMetrics().density) * i14;
        this.mTop = i24 / 2;
        this.mBottom = i25 / 2;
        this.mLeft = i27;
        this.mRight = i26;
        this.mHeader = i18 + i24;
        this.mFooter = i19 + i25;
    }

    public RecyclerDividerDecoration(Context context, int i14, int i15, int i16, boolean z14) {
        this(context, i14, i14, i14, i14, i15, i16, z14);
    }
}
