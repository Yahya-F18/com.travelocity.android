package cd2;

import cd2.AbstractC7918j1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyListInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "resource", "Lkotlin/Function0;", "", "onWebViewClosed", "Lcd2/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcd2/j1;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.k1 */
/* loaded from: classes19.dex */
public final class C7923k1 {
    @NotNull
    /* renamed from: a */
    public static final AbstractC7918j1 m32570a(@NotNull String linkName, @NotNull String resource, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(resource, "resource");
        return Intrinsics.m123810e(linkName, "Sort disclaimer") ? new AbstractC7918j1.q0(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(resource), null, 2, null), function0) : new AbstractC7918j1.r(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(resource), null, 2, null));
    }
}
