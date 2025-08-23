package fx2;

import android.os.Bundle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModelSaver;
import ex2.TypeaheadData;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import tz2.InterfaceC74590v;

/* compiled from: TypeaheadViewModelSaver.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u0003*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lfx2/h;", "Lx0/k;", "Lfx2/e;", "Landroid/os/Bundle;", "Lex2/l;", "typeaheadData", "Ltz2/v;", "tracking", "Lmd0/u40;", "contextInput", "Lkotlin/Function1;", "", "", "drawableFinder", "<init>", "(Lex2/l;Ltz2/v;Lmd0/u40;Lkotlin/jvm/functions/Function1;)V", "Lx0/m;", "value", "b", "(Lx0/m;Lfx2/e;)Landroid/os/Bundle;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Bundle;)Lfx2/e;", "Lex2/l;", "Ltz2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/u40;", "d", "Lkotlin/jvm/functions/Function1;", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fx2.h */
/* loaded from: classes2.dex */
public final class C28493h implements InterfaceC81233k<C28490e, Bundle> {

    /* renamed from: f */
    public static final int f105688f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TypeaheadData typeaheadData;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Integer> drawableFinder;

    /* JADX WARN: Multi-variable type inference failed */
    public C28493h(@NotNull TypeaheadData typeaheadData, @NotNull InterfaceC74590v tracking, @NotNull ContextInput contextInput, @NotNull Function1<? super String, Integer> drawableFinder) {
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(drawableFinder, "drawableFinder");
        this.typeaheadData = typeaheadData;
        this.tracking = tracking;
        this.contextInput = contextInput;
        this.drawableFinder = drawableFinder;
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C28490e restore(@NotNull Bundle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        TypeaheadData typeaheadData = this.typeaheadData;
        String string = value.getString(TypeaheadViewModelSaver.INPUT_KEY, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C28490e(typeaheadData.m76890a((16379 & 1) != 0 ? typeaheadData.isDestination : false, (16379 & 2) != 0 ? typeaheadData.textFieldPlaceHolder : null, (16379 & 4) != 0 ? typeaheadData.inputValue : string, (16379 & 8) != 0 ? typeaheadData.debounceRate : null, (16379 & 16) != 0 ? typeaheadData.myLocationText : null, (16379 & 32) != 0 ? typeaheadData.showMyLocation : false, (16379 & 64) != 0 ? typeaheadData.selectedItemsTitle : null, (16379 & 128) != 0 ? typeaheadData.emptyResultsPlaceholder : null, (16379 & 256) != 0 ? typeaheadData.emptyResultsPrimary : null, (16379 & 512) != 0 ? typeaheadData.emptyResultsSecondary : null, (16379 & 1024) != 0 ? typeaheadData.destinationCoordinates : null, (16379 & 2048) != 0 ? typeaheadData.showLoadingSkeleton : false, (16379 & 4096) != 0 ? typeaheadData.analytics : null, (16379 & Segment.SIZE) != 0 ? typeaheadData.showSearchInputTextItem : false), this.tracking, this.contextInput, this.drawableFinder);
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bundle save(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C28490e value) {
        Intrinsics.checkNotNullParameter(interfaceC81235m, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        return C33545c.m99648b(TuplesKt.m122991a(TypeaheadViewModelSaver.INPUT_KEY, value.m84875C3().getValue().getInput()));
    }
}
