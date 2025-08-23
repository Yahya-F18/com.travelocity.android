package p761y1;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p796z1.C86438a;
import p796z1.C86445h;

/* compiled from: TextLayout.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ly1/f;", "", "<init>", "()V", "Ly1/x0;", "layout", "Landroid/graphics/RectF;", "rectF", "", "granularity", "Lkotlin/Function2;", "", "inclusionStrategy", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly1/x0;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y1.f */
/* loaded from: classes.dex */
public final class C84545f {

    /* renamed from: a */
    @NotNull
    public static final C84545f f348274a = new C84545f();

    /* renamed from: b */
    public static final boolean m266089b(Function2 function2, RectF rectF, RectF rectF2) {
        return ((Boolean) function2.invoke(rectF, rectF2)).booleanValue();
    }

    /* renamed from: c */
    public final int[] m266090c(@NotNull C84582x0 layout, @NotNull RectF rectF, int granularity, @NotNull final Function2<? super RectF, ? super RectF, Boolean> inclusionStrategy) {
        SegmentFinder segmentFinderM266058a;
        if (granularity == 1) {
            segmentFinderM266058a = C86438a.f356724a.m271225a(new C86445h(layout.m266181G(), layout.m266183I()));
        } else {
            C84541d.m266082a();
            segmentFinderM266058a = C84534a.m266058a(C84539c.m266078a(layout.m266181G(), layout.getTextPaint()));
        }
        return layout.getLayout().getRangeForRect(rectF, segmentFinderM266058a, new Layout.TextInclusionStrategy() { // from class: y1.e
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return C84545f.m266089b(inclusionStrategy, rectF2, rectF3);
            }
        });
    }
}
