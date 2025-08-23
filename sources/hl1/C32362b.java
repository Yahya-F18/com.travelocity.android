package hl1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import il1.BookingServicingTravelerSelectorData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingCustomTriggerTravelerSelectorFragment;

/* compiled from: BookingServicingLodgingChangeVMFactory.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R,\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lhl1/b;", "Landroidx/lifecycle/g1$c;", "Lre/b4;", "fragment", "Lil1/c;", "data", "Lkotlin/Function2;", "", "", "", "doneButtonAction", "<init>", "(Lre/b4;Lil1/c;Lkotlin/jvm/functions/Function2;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Lre/b4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lil1/c;", "d", "Lkotlin/jvm/functions/Function2;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hl1.b */
/* loaded from: classes18.dex */
public final class C32362b implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BookingServicingCustomTriggerTravelerSelectorFragment fragment;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final BookingServicingTravelerSelectorData data;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function2<Integer, List<Integer>, Unit> doneButtonAction;

    /* JADX WARN: Multi-variable type inference failed */
    public C32362b(@NotNull BookingServicingCustomTriggerTravelerSelectorFragment fragment, @NotNull BookingServicingTravelerSelectorData data, @NotNull Function2<? super Integer, ? super List<Integer>, Unit> doneButtonAction) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(doneButtonAction, "doneButtonAction");
        this.fragment = fragment;
        this.data = data;
        this.doneButtonAction = doneButtonAction;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C32361a(this.fragment, this.data.getAdultCount(), this.data.m104344b(), this.doneButtonAction, this.data.getMinAdultsPerRoom(), this.data.getMaxTravelerLimit(), this.data.getMinChildrenPerRoom(), this.data.getMaxChildrenPerRoom());
    }
}
