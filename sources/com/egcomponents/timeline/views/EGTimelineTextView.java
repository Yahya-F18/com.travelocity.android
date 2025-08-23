package com.egcomponents.timeline.views;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatTextView;
import com.egcomponents.C9494R;
import com.egcomponents.timeline.views.EGTimelineTextView;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p005a3.C0149a;
import p167d3.C21209a;
import v43.C77262a;
import w43.EnumC78871l;

/* compiled from: EGTimelineTextView.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/egcomponents/timeline/views/EGTimelineTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lw43/l;", "state", "", PhoneLaunchActivity.TAG, "(Lw43/l;)V", "g", "()V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGTimelineTextView extends AppCompatTextView {
    /* renamed from: h */
    public static final void m37178h(EGTimelineTextView eGTimelineTextView) {
        eGTimelineTextView.setBackgroundResource(C9494R.drawable.bg_rounded_text);
    }

    @SuppressLint({"ResourceAsColor", "ResourceType"})
    /* renamed from: f */
    public final void m37179f(EnumC78871l state) {
        setTextAppearance(C9494R.style.TimelineWindowLabelStyle);
        if (state == EnumC78871l.f323630d) {
            Drawable drawable = C0149a.getDrawable(getContext(), C18515R.drawable.icon__check_circle);
            if (drawable != null) {
                C21209a.m62331n(drawable, C0149a.getColor(getContext(), C18515R.color.accent__1__500));
            }
            setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            setCompoundDrawablePadding(C77262a.m242521a(resources, C18515R.dimen.spacing__0x__half));
            Resources resources2 = getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            int iM242521a = C77262a.m242521a(resources2, C18515R.dimen.spacing__0x__half);
            Resources resources3 = getResources();
            Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
            int iM242521a2 = C77262a.m242521a(resources3, C18515R.dimen.spacing__0x__half);
            Resources resources4 = getResources();
            Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
            int iM242521a3 = C77262a.m242521a(resources4, C18515R.dimen.spacing__2x);
            Resources resources5 = getResources();
            Intrinsics.checkNotNullExpressionValue(resources5, "getResources(...)");
            setPadding(iM242521a, iM242521a2, iM242521a3, C77262a.m242521a(resources5, C18515R.dimen.spacing__0x__half));
        } else {
            setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            Resources resources6 = getResources();
            Intrinsics.checkNotNullExpressionValue(resources6, "getResources(...)");
            int iM242521a4 = C77262a.m242521a(resources6, C18515R.dimen.spacing__2x);
            Resources resources7 = getResources();
            Intrinsics.checkNotNullExpressionValue(resources7, "getResources(...)");
            int iM242521a5 = C77262a.m242521a(resources7, C18515R.dimen.spacing__1x);
            Resources resources8 = getResources();
            Intrinsics.checkNotNullExpressionValue(resources8, "getResources(...)");
            int iM242521a6 = C77262a.m242521a(resources8, C18515R.dimen.spacing__2x);
            Resources resources9 = getResources();
            Intrinsics.checkNotNullExpressionValue(resources9, "getResources(...)");
            setPadding(iM242521a4, iM242521a5, iM242521a6, C77262a.m242521a(resources9, C18515R.dimen.spacing__1x));
            if (state == EnumC78871l.f323631e) {
                setTextAppearance(C9494R.style.TimelineWindowLabelStylePast);
            } else {
                setTextAppearance(C9494R.style.TimelineWindowLabelStyleFuture);
            }
        }
        m37180g();
    }

    /* renamed from: g */
    public final void m37180g() {
        post(new Runnable() { // from class: w43.b
            @Override // java.lang.Runnable
            public final void run() {
                EGTimelineTextView.m37178h(this.f323609d);
            }
        });
    }
}
