package jp2;

import android.os.Bundle;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository;
import ie.TypeaheadInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeaheadData;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import od3.EGDSTypeaheadListItem;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p760y0.SnapshotStateList;
import qp2.C62891e;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;

/* compiled from: TypeaheadViewModelSaver.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BY\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Ljp2/i;", "Lx0/k;", "Ljp2/d;", "Landroid/os/Bundle;", "Lfp2/m2;", "typeaheadData", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;", "suggestionRepo", "Lkotlin/Lazy;", "Lqp2/e;", "googlePlacesRepository", "", "supportPlayback", "Lie/v0;", "typeaheadInfo", "Ltz2/o;", "experimentProvider", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetryProvider", "<init>", "(Lfp2/m2;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;Lkotlin/Lazy;ZLie/v0;Ltz2/o;Ltz2/v;Ltz2/u;)V", "Lx0/m;", "value", "b", "(Lx0/m;Ljp2/d;)Landroid/os/Bundle;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Bundle;)Ljp2/d;", "Lfp2/m2;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepository;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "d", "Z", "e", "Lie/v0;", PhoneLaunchActivity.TAG, "Ltz2/o;", "g", "Ltz2/v;", "h", "Ltz2/u;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jp2.i */
/* loaded from: classes2.dex */
public final class C37759i implements InterfaceC81233k<C37754d, Bundle> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TypeaheadData typeaheadData;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TypeAheadRepository suggestionRepo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy<C62891e> googlePlacesRepository;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean supportPlayback;

    /* renamed from: e, reason: from kotlin metadata */
    public final TypeaheadInfo typeaheadInfo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC74589u telemetryProvider;

    public C37759i(@NotNull TypeaheadData typeaheadData, @NotNull TypeAheadRepository suggestionRepo, @NotNull Lazy<C62891e> googlePlacesRepository, boolean z14, TypeaheadInfo typeaheadInfo, @NotNull AbstractC74583o experimentProvider, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(suggestionRepo, "suggestionRepo");
        Intrinsics.checkNotNullParameter(googlePlacesRepository, "googlePlacesRepository");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.typeaheadData = typeaheadData;
        this.suggestionRepo = suggestionRepo;
        this.googlePlacesRepository = googlePlacesRepository;
        this.supportPlayback = z14;
        this.typeaheadInfo = typeaheadInfo;
        this.experimentProvider = experimentProvider;
        this.tracking = interfaceC74590v;
        this.telemetryProvider = interfaceC74589u;
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C37754d restore(@NotNull Bundle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C37754d c37754d = new C37754d(this.typeaheadData, this.suggestionRepo, this.googlePlacesRepository, this.supportPlayback, this.typeaheadInfo, this.experimentProvider, null, this.tracking, this.telemetryProvider, 64, null);
        c37754d.getInputValue().setValue(value.getString("KEY_INPUT", ""));
        c37754d.m113064r3().clear();
        ArrayList<String> stringArrayList = value.getStringArrayList("KEY_PREFILLED_SELECTED_ITEMS");
        if (stringArrayList != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : stringArrayList) {
                Intrinsics.m123812g(str);
                List listSplit$default = StringsKt.split$default(str, new String[]{"--"}, false, 0, 6, null);
                EGDSTypeaheadListItem eGDSTypeaheadListItem = (listSplit$default.size() > 2 || listSplit$default.isEmpty()) ? null : new EGDSTypeaheadListItem((String) listSplit$default.get(0), (String) CollectionsKt.m123365x0(listSplit$default, 1), null, 4, null);
                if (eGDSTypeaheadListItem != null) {
                    arrayList.add(eGDSTypeaheadListItem);
                }
            }
            c37754d.m113064r3().addAll(arrayList);
        }
        return c37754d;
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bundle save(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C37754d value) {
        Intrinsics.checkNotNullParameter(interfaceC81235m, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Pair pairM122991a = TuplesKt.m122991a("KEY_INPUT", value.getInputValue().getValue());
        SnapshotStateList<InterfaceC57374c> snapshotStateListM113064r3 = value.m113064r3();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(snapshotStateListM113064r3, 10));
        for (InterfaceC57374c interfaceC57374c : snapshotStateListM113064r3) {
            arrayList.add(interfaceC57374c.getSubtext() == null ? interfaceC57374c.getText() : interfaceC57374c.getText() + "--" + interfaceC57374c.getSubtext());
        }
        return C33545c.m99648b(pairM122991a, TuplesKt.m122991a("KEY_PREFILLED_SELECTED_ITEMS", arrayList));
    }

    public /* synthetic */ C37759i(TypeaheadData typeaheadData, TypeAheadRepository typeAheadRepository, Lazy lazy, boolean z14, TypeaheadInfo typeaheadInfo, AbstractC74583o abstractC74583o, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeaheadData, typeAheadRepository, lazy, z14, (i14 & 16) != 0 ? null : typeaheadInfo, abstractC74583o, (i14 & 64) != 0 ? null : interfaceC74590v, (i14 & 128) != 0 ? null : interfaceC74589u);
    }
}
