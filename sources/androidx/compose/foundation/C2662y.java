package androidx.compose.foundation;

import android.content.Context;
import android.widget.EdgeEffect;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;

/* compiled from: AndroidOverscroll.android.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\nJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\r\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\r\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\r\u0010\u001e\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u0018\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0016H\u0002¢\u0006\u0004\b%\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010-R\u0018\u00103\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0018\u00104\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010-R\u0018\u00105\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010-R\u001a\u00108\u001a\u00020\b*\u0004\u0018\u00010\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001a\u0010:\u001a\u00020\b*\u0004\u0018\u00010\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, m122960d2 = {"Landroidx/compose/foundation/y;", "", "Landroid/content/Context;", "context", "", "glowColor", "<init>", "(Landroid/content/Context;I)V", "", "A", "()Z", "q", "t", "w", "z", "p", "s", Defaults.ABLY_VERSION_PARAM, "y", "o", "r", "u", "Landroid/widget/EdgeEffect;", "l", "()Landroid/widget/EdgeEffect;", PhoneLaunchActivity.TAG, "h", "j", "m", "g", "i", "k", "Ll2/r;", "size", "", "B", "(J)V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "d", "Landroid/widget/EdgeEffect;", "topEffect", "bottomEffect", "leftEffect", "rightEffect", "topEffectNegation", "bottomEffectNegation", "leftEffectNegation", "rightEffectNegation", "x", "(Landroid/widget/EdgeEffect;)Z", "isStretched", "n", "isAnimating", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.y */
/* loaded from: classes.dex */
public final class C2662y {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public final int glowColor;

    /* renamed from: c, reason: from kotlin metadata */
    public long size = C42769r.INSTANCE.m134850a();

    /* renamed from: d, reason: from kotlin metadata */
    public EdgeEffect topEffect;

    /* renamed from: e, reason: from kotlin metadata */
    public EdgeEffect bottomEffect;

    /* renamed from: f, reason: from kotlin metadata */
    public EdgeEffect leftEffect;

    /* renamed from: g, reason: from kotlin metadata */
    public EdgeEffect rightEffect;

    /* renamed from: h, reason: from kotlin metadata */
    public EdgeEffect topEffectNegation;

    /* renamed from: i, reason: from kotlin metadata */
    public EdgeEffect bottomEffectNegation;

    /* renamed from: j, reason: from kotlin metadata */
    public EdgeEffect leftEffectNegation;

    /* renamed from: k, reason: from kotlin metadata */
    public EdgeEffect rightEffectNegation;

    public C2662y(@NotNull Context context, int i14) {
        this.context = context;
        this.glowColor = i14;
    }

    /* renamed from: A */
    public final boolean m10505A() {
        return m10526x(this.topEffect);
    }

    /* renamed from: B */
    public final void m10506B(long size) {
        this.size = size;
        EdgeEffect edgeEffect = this.topEffect;
        if (edgeEffect != null) {
            edgeEffect.setSize(C42769r.m134846g(size), C42769r.m134845f(size));
        }
        EdgeEffect edgeEffect2 = this.bottomEffect;
        if (edgeEffect2 != null) {
            edgeEffect2.setSize(C42769r.m134846g(size), C42769r.m134845f(size));
        }
        EdgeEffect edgeEffect3 = this.leftEffect;
        if (edgeEffect3 != null) {
            edgeEffect3.setSize(C42769r.m134845f(size), C42769r.m134846g(size));
        }
        EdgeEffect edgeEffect4 = this.rightEffect;
        if (edgeEffect4 != null) {
            edgeEffect4.setSize(C42769r.m134845f(size), C42769r.m134846g(size));
        }
        EdgeEffect edgeEffect5 = this.topEffectNegation;
        if (edgeEffect5 != null) {
            edgeEffect5.setSize(C42769r.m134846g(size), C42769r.m134845f(size));
        }
        EdgeEffect edgeEffect6 = this.bottomEffectNegation;
        if (edgeEffect6 != null) {
            edgeEffect6.setSize(C42769r.m134846g(size), C42769r.m134845f(size));
        }
        EdgeEffect edgeEffect7 = this.leftEffectNegation;
        if (edgeEffect7 != null) {
            edgeEffect7.setSize(C42769r.m134845f(size), C42769r.m134846g(size));
        }
        EdgeEffect edgeEffect8 = this.rightEffectNegation;
        if (edgeEffect8 != null) {
            edgeEffect8.setSize(C42769r.m134845f(size), C42769r.m134846g(size));
        }
    }

    /* renamed from: e */
    public final EdgeEffect m10507e() {
        EdgeEffect edgeEffectM10496a = C2660x.f13787a.m10496a(this.context);
        edgeEffectM10496a.setColor(this.glowColor);
        if (!C42769r.m134844e(this.size, C42769r.INSTANCE.m134850a())) {
            edgeEffectM10496a.setSize(C42769r.m134846g(this.size), C42769r.m134845f(this.size));
        }
        return edgeEffectM10496a;
    }

    @NotNull
    /* renamed from: f */
    public final EdgeEffect m10508f() {
        EdgeEffect edgeEffect = this.bottomEffect;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10507e = m10507e();
        this.bottomEffect = edgeEffectM10507e;
        return edgeEffectM10507e;
    }

    @NotNull
    /* renamed from: g */
    public final EdgeEffect m10509g() {
        EdgeEffect edgeEffect = this.bottomEffectNegation;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10507e = m10507e();
        this.bottomEffectNegation = edgeEffectM10507e;
        return edgeEffectM10507e;
    }

    @NotNull
    /* renamed from: h */
    public final EdgeEffect m10510h() {
        EdgeEffect edgeEffect = this.leftEffect;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10507e = m10507e();
        this.leftEffect = edgeEffectM10507e;
        return edgeEffectM10507e;
    }

    @NotNull
    /* renamed from: i */
    public final EdgeEffect m10511i() {
        EdgeEffect edgeEffect = this.leftEffectNegation;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10507e = m10507e();
        this.leftEffectNegation = edgeEffectM10507e;
        return edgeEffectM10507e;
    }

    @NotNull
    /* renamed from: j */
    public final EdgeEffect m10512j() {
        EdgeEffect edgeEffect = this.rightEffect;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10507e = m10507e();
        this.rightEffect = edgeEffectM10507e;
        return edgeEffectM10507e;
    }

    @NotNull
    /* renamed from: k */
    public final EdgeEffect m10513k() {
        EdgeEffect edgeEffect = this.rightEffectNegation;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10507e = m10507e();
        this.rightEffectNegation = edgeEffectM10507e;
        return edgeEffectM10507e;
    }

    @NotNull
    /* renamed from: l */
    public final EdgeEffect m10514l() {
        EdgeEffect edgeEffect = this.topEffect;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10507e = m10507e();
        this.topEffect = edgeEffectM10507e;
        return edgeEffectM10507e;
    }

    @NotNull
    /* renamed from: m */
    public final EdgeEffect m10515m() {
        EdgeEffect edgeEffect = this.topEffectNegation;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10507e = m10507e();
        this.topEffectNegation = edgeEffectM10507e;
        return edgeEffectM10507e;
    }

    /* renamed from: n */
    public final boolean m10516n(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    /* renamed from: o */
    public final boolean m10517o() {
        return m10516n(this.bottomEffect);
    }

    /* renamed from: p */
    public final boolean m10518p() {
        return m10526x(this.bottomEffectNegation);
    }

    /* renamed from: q */
    public final boolean m10519q() {
        return m10526x(this.bottomEffect);
    }

    /* renamed from: r */
    public final boolean m10520r() {
        return m10516n(this.leftEffect);
    }

    /* renamed from: s */
    public final boolean m10521s() {
        return m10526x(this.leftEffectNegation);
    }

    /* renamed from: t */
    public final boolean m10522t() {
        return m10526x(this.leftEffect);
    }

    /* renamed from: u */
    public final boolean m10523u() {
        return m10516n(this.rightEffect);
    }

    /* renamed from: v */
    public final boolean m10524v() {
        return m10526x(this.rightEffectNegation);
    }

    /* renamed from: w */
    public final boolean m10525w() {
        return m10526x(this.rightEffect);
    }

    /* renamed from: x */
    public final boolean m10526x(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !(C2660x.f13787a.m10497b(edgeEffect) == 0.0f);
    }

    /* renamed from: y */
    public final boolean m10527y() {
        return m10516n(this.topEffect);
    }

    /* renamed from: z */
    public final boolean m10528z() {
        return m10526x(this.topEffectNegation);
    }
}
