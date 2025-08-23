package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* compiled from: ListViewAutoScrollHelper.java */
/* renamed from: androidx.core.widget.f */
/* loaded from: classes.dex */
public class C3775f extends AbstractViewOnTouchListenerC3770a {

    /* renamed from: v */
    public final ListView f21256v;

    public C3775f(@NonNull ListView listView) {
        super(listView);
        this.f21256v = listView;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC3770a
    /* renamed from: a */
    public boolean mo16553a(int i14) {
        return false;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC3770a
    /* renamed from: b */
    public boolean mo16554b(int i14) {
        ListView listView = this.f21256v;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i15 = firstVisiblePosition + childCount;
        if (i14 > 0) {
            if (i15 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i14 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC3770a
    /* renamed from: j */
    public void mo16560j(int i14, int i15) {
        this.f21256v.scrollListBy(i15);
    }
}
