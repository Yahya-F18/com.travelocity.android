package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: StylusHandwriting.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a)\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001a\u0010\r\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "Lkotlin/Function0;", "onHandwritingSlopExceeded", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", "HandwritingBoundsVerticalOffset", "HandwritingBoundsHorizontalOffset", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.handwriting.c */
/* loaded from: classes.dex */
public final class C2390c {

    /* renamed from: a */
    public static final float f12412a = C42759h.m134762p(40);

    /* renamed from: b */
    public static final float f12413b = C42759h.m134762p(10);

    /* renamed from: a */
    public static final float m9023a() {
        return f12413b;
    }

    /* renamed from: b */
    public static final float m9024b() {
        return f12412a;
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m9025c(@NotNull Modifier modifier, boolean z14, @NotNull Function0<Boolean> function0) {
        return (z14 && C2393f.m9032a()) ? C1998d1.m7349l(modifier.then(new StylusHandwritingElementWithNegativePadding(function0)), f12413b, f12412a) : modifier;
    }
}
