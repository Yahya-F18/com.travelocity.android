package hp2;

import android.content.res.Resources;
import android.os.Bundle;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gp2.C30540b;
import hp2.InterfaceC32704a;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeaheadData;
import kotlin.jvm.internal.Intrinsics;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import tj0.InterfaceC72640c0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;

/* compiled from: SearchLocationViewModelSaver.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B?\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lhp2/f;", "Lx0/k;", "Lhp2/c;", "Landroid/os/Bundle;", "Lfp2/m2;", "typeaheadData", "Ltz2/o;", "experimentProvider", "Ltz2/v;", "tracking", "Ltj0/c0;", "performanceProvider", "Lgp2/b;", "searchLocationContextWrapper", "Lmd0/zl2;", "pageLocation", "<init>", "(Lfp2/m2;Ltz2/o;Ltz2/v;Ltj0/c0;Lgp2/b;Lmd0/zl2;)V", "Lx0/m;", "value", "b", "(Lx0/m;Lhp2/c;)Landroid/os/Bundle;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Bundle;)Lhp2/c;", "Lfp2/m2;", "Ltz2/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltz2/v;", "d", "Ltj0/c0;", "e", "Lgp2/b;", PhoneLaunchActivity.TAG, "Lmd0/zl2;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp2.f */
/* loaded from: classes2.dex */
public final class C32709f implements InterfaceC81233k<C32706c, Bundle> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TypeaheadData typeaheadData;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC72640c0 performanceProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C30540b searchLocationContextWrapper;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final zl2 pageLocation;

    public C32709f(@NotNull TypeaheadData typeaheadData, @NotNull AbstractC74583o experimentProvider, InterfaceC74590v interfaceC74590v, InterfaceC72640c0 interfaceC72640c0, @NotNull C30540b searchLocationContextWrapper, @NotNull zl2 pageLocation) {
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(searchLocationContextWrapper, "searchLocationContextWrapper");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        this.typeaheadData = typeaheadData;
        this.experimentProvider = experimentProvider;
        this.tracking = interfaceC74590v;
        this.performanceProvider = interfaceC72640c0;
        this.searchLocationContextWrapper = searchLocationContextWrapper;
        this.pageLocation = pageLocation;
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C32706c restore(@NotNull Bundle value) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(value, "value");
        C32706c c32706c = new C32706c(this.typeaheadData, null, this.experimentProvider, null, this.tracking, this.performanceProvider, this.searchLocationContextWrapper, this.pageLocation, 10, null);
        String string = value.getString("KEY_INPUT", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c32706c.m96895c(new InterfaceC32704a.c(string));
        return c32706c;
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bundle save(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C32706c value) {
        Intrinsics.checkNotNullParameter(interfaceC81235m, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        return C33545c.m99648b(TuplesKt.m122991a("KEY_INPUT", value.m96894b().getValue().getInputValue()));
    }
}
