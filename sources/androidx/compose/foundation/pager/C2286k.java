package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.AbstractC2173m;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutPager.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BZ\u0012#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012,\u0010\r\u001a(\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fR7\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R=\u0010\r\u001a(\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/foundation/pager/k;", "Landroidx/compose/foundation/lazy/layout/m$a;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/u;", "", "Lkotlin/ExtensionFunctionType;", "item", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "getKey", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function4;", "()Lkotlin/jvm/functions/Function4;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.k */
/* loaded from: classes.dex */
public final class C2286k implements AbstractC2173m.a {

    /* renamed from: a, reason: from kotlin metadata */
    public final Function1<Integer, Object> key;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> item;

    /* JADX WARN: Multi-variable type inference failed */
    public C2286k(Function1<? super Integer, ? extends Object> function1, @NotNull Function4<? super InterfaceC2296u, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
        this.key = function1;
        this.item = function4;
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> m8565a() {
        return this.item;
    }

    @Override // androidx.compose.foundation.lazy.layout.AbstractC2173m.a
    public Function1<Integer, Object> getKey() {
        return this.key;
    }
}
