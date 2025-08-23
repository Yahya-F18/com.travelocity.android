package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.AbstractC2173m;
import androidx.compose.foundation.lazy.layout.C2176n0;
import androidx.compose.foundation.lazy.layout.InterfaceC2153c;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutPager.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bb\u0012,\u0010\u000b\u001a(\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\b\n\u0012#\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012R=\u0010\u000b\u001a(\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\b\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R4\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Landroidx/compose/foundation/pager/o;", "Landroidx/compose/foundation/lazy/layout/m;", "Landroidx/compose/foundation/pager/k;", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/u;", "", "Lkotlin/ParameterName;", "name", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "Lkotlin/ExtensionFunctionType;", "pageContent", "Lkotlin/Function1;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "pageCount", "<init>", "(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function4;", "getPageContent", "()Lkotlin/jvm/functions/Function4;", "b", "Lkotlin/jvm/functions/Function1;", "getKey", "()Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getPageCount", "()I", "Landroidx/compose/foundation/lazy/layout/c;", "d", "Landroidx/compose/foundation/lazy/layout/c;", "n", "()Landroidx/compose/foundation/lazy/layout/c;", "intervals", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.o */
/* loaded from: classes.dex */
public final class C2290o extends AbstractC2173m<C2286k> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> pageContent;

    /* renamed from: b, reason: from kotlin metadata */
    public final Function1<Integer, Object> key;

    /* renamed from: c, reason: from kotlin metadata */
    public final int pageCount;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2153c<C2286k> intervals;

    /* JADX WARN: Multi-variable type inference failed */
    public C2290o(@NotNull Function4<? super InterfaceC2296u, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function1<? super Integer, ? extends Object> function1, int i14) {
        this.pageContent = function4;
        this.key = function1;
        this.pageCount = i14;
        C2176n0 c2176n0 = new C2176n0();
        c2176n0.m8154b(i14, new C2286k(function1, function4));
        this.intervals = c2176n0;
    }

    @Override // androidx.compose.foundation.lazy.layout.AbstractC2173m
    @NotNull
    /* renamed from: n */
    public InterfaceC2153c<C2286k> mo7878n() {
        return this.intervals;
    }
}
