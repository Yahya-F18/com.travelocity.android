package com.expedia.bookings.androidcommon.searchentry;

import com.expedia.bookings.androidcommon.action.LobAction;
import com.expedia.bookings.androidcommon.action.NavigateToCarsSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToCruiseSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToFlightsSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToLXSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToLodgingSearchFormAction;
import com.expedia.bookings.androidcommon.action.NavigateToPackagesSearchFormAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSelectorActionFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactoryImpl;", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;", "<init>", "()V", "Lmd0/s73;", "type", "Lcom/expedia/bookings/androidcommon/action/LobAction;", "lobAction", "(Lmd0/s73;)Lcom/expedia/bookings/androidcommon/action/LobAction;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ProductSelectorActionFactoryImpl implements ProductSelectorActionFactory {
    public static final int $stable = 0;

    /* compiled from: ProductSelectorActionFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[s73.values().length];
            try {
                iArr[s73.f199649g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s73.f199650h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s73.f199651i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[s73.f199653k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[s73.f199655m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[s73.f199654l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[s73.f199656n.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.androidcommon.searchentry.ProductSelectorActionFactory
    @NotNull
    public LobAction lobAction(@NotNull s73 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i14 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (i14) {
            case 1:
                return NavigateToLXSearchFormAction.INSTANCE;
            case 2:
                return new NavigateToCarsSearchFormAction(objArr2 == true ? 1 : 0, 1, objArr == true ? 1 : 0);
            case 3:
                return NavigateToCruiseSearchFormAction.INSTANCE;
            case 4:
                return new NavigateToFlightsSearchFormAction(str, objArr4 == true ? 1 : 0, 3, objArr3 == true ? 1 : 0);
            case 5:
                return new NavigateToPackagesSearchFormAction(null, null, null, 7, null);
            case 6:
            case 7:
                return new NavigateToLodgingSearchFormAction(null, null, null, 7, null);
            default:
                return new NavigateToLodgingSearchFormAction(null, null, null, 7, null);
        }
    }
}
