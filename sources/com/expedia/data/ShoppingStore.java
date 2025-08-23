package com.expedia.data;

import android.os.Bundle;
import androidx.view.AbstractC4086d1;
import androidx.view.C4135s0;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.data.cars.CarUniversalSearchParams;
import com.expedia.data.lodging.LodgingDetailParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.data.mappers.productsearch.CarSearchParamsMapperKt;
import com.expedia.utils.GsonExtensionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p695w7.C78942c;

/* compiled from: ShoppingStore.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006+"}, m122960d2 = {"Lcom/expedia/data/ShoppingStore;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/s0;)V", "Lcom/expedia/data/UniversalSearchParams;", "newSearchParams", "", "updateSearchParams", "(Lcom/expedia/data/UniversalSearchParams;)V", "onRestoreState", "()V", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "lob", "Landroid/os/Bundle;", "onSaveState", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Landroid/os/Bundle;", "setDefaultUniversalSearchParams", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Lcom/expedia/data/UniversalSearchParams;", "registerOnSaveInstanceState", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)V", "Landroidx/lifecycle/s0;", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "Z", "getShopWithPoints", "()Z", "setShopWithPoints", "(Z)V", "_universalSearchParams", "Lcom/expedia/data/UniversalSearchParams;", "Lcom/expedia/data/UniversalDetailParams;", "universalDetailParams", "Lcom/expedia/data/UniversalDetailParams;", "getUniversalDetailParams", "()Lcom/expedia/data/UniversalDetailParams;", "setUniversalDetailParams", "(Lcom/expedia/data/UniversalDetailParams;)V", "getUniversalSearchParams", "()Lcom/expedia/data/UniversalSearchParams;", "universalSearchParams", "Companion", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ShoppingStore extends AbstractC4086d1 {

    @NotNull
    public static final String KEY_SHOPPING_STORE_DETAIL_PARAMS = "shopping_store_detail_params_key";

    @NotNull
    public static final String KEY_SHOPPING_STORE_LOB = "shopping_store_lob_key";

    @NotNull
    public static final String KEY_SHOPPING_STORE_SAVED_STATE_PROVIDER = "shopping_store_key";

    @NotNull
    public static final String KEY_SHOPPING_STORE_SEARCH_PARAMS = "shopping_store_search_params_key";

    @NotNull
    public static final String KEY_SHOPPING_STORE_SHOP_WITH_POINTS = "shopping_store_shop_with_points_key";

    @NotNull
    private UniversalSearchParams _universalSearchParams;

    @NotNull
    private final C4135s0 savedStateHandle;
    private boolean shopWithPoints;

    @NotNull
    private UniversalDetailParams universalDetailParams;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ShoppingStore.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/data/ShoppingStore$Companion;", "", "<init>", "()V", "KEY_SHOPPING_STORE_SAVED_STATE_PROVIDER", "", "getKEY_SHOPPING_STORE_SAVED_STATE_PROVIDER$annotations", "KEY_SHOPPING_STORE_LOB", "getKEY_SHOPPING_STORE_LOB$annotations", "KEY_SHOPPING_STORE_SEARCH_PARAMS", "getKEY_SHOPPING_STORE_SEARCH_PARAMS$annotations", "KEY_SHOPPING_STORE_DETAIL_PARAMS", "getKEY_SHOPPING_STORE_DETAIL_PARAMS$annotations", "KEY_SHOPPING_STORE_SHOP_WITH_POINTS", "getKEY_SHOPPING_STORE_SHOP_WITH_POINTS$annotations", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void getKEY_SHOPPING_STORE_DETAIL_PARAMS$annotations() {
        }

        public static /* synthetic */ void getKEY_SHOPPING_STORE_LOB$annotations() {
        }

        public static /* synthetic */ void getKEY_SHOPPING_STORE_SAVED_STATE_PROVIDER$annotations() {
        }

        public static /* synthetic */ void getKEY_SHOPPING_STORE_SEARCH_PARAMS$annotations() {
        }

        public static /* synthetic */ void getKEY_SHOPPING_STORE_SHOP_WITH_POINTS$annotations() {
        }
    }

    /* compiled from: ShoppingStore.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShoppingStore(@NotNull C4135s0 savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this._universalSearchParams = new UniversalSearchParams(null, null, null, null, 0, null, this.shopWithPoints, null, 191, null);
        this.universalDetailParams = new UniversalDetailParams(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        onRestoreState();
    }

    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    @NotNull
    public final UniversalDetailParams getUniversalDetailParams() {
        return this.universalDetailParams;
    }

    @NotNull
    /* renamed from: getUniversalSearchParams, reason: from getter */
    public final UniversalSearchParams get_universalSearchParams() {
        return this._universalSearchParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRestoreState() {
        /*
            r17 = this;
            r0 = r17
            androidx.lifecycle.s0 r1 = r0.savedStateHandle
            java.lang.String r2 = "shopping_store_key"
            java.lang.Object r1 = r1.m18773g(r2)
            android.os.Bundle r1 = (android.os.Bundle) r1
            if (r1 == 0) goto L1e
            java.lang.String r3 = "shopping_store_lob_key"
            java.lang.String r3 = r1.getString(r3)
            if (r3 == 0) goto L1e
            com.expedia.bookings.platformfeatures.LineOfBusiness r3 = com.expedia.bookings.platformfeatures.LineOfBusiness.valueOf(r3)
            if (r3 != 0) goto L20
        L1e:
            com.expedia.bookings.platformfeatures.LineOfBusiness r3 = com.expedia.bookings.platformfeatures.LineOfBusiness.NONE
        L20:
            r4 = 0
            int[] r5 = com.expedia.data.ShoppingStore.WhenMappings.$EnumSwitchMapping$0     // Catch: java.lang.RuntimeException -> L6f
            int r6 = r3.ordinal()     // Catch: java.lang.RuntimeException -> L6f
            r5 = r5[r6]     // Catch: java.lang.RuntimeException -> L6f
            r6 = 1
            java.lang.String r7 = "shopping_store_search_params_key"
            if (r5 == r6) goto L51
            r6 = 2
            if (r5 == r6) goto L33
            goto L6f
        L33:
            if (r1 == 0) goto L6f
            java.lang.String r5 = r1.getString(r7)     // Catch: java.lang.RuntimeException -> L6f
            if (r5 == 0) goto L4d
            com.google.gson.e r6 = com.expedia.utils.GsonExtensionsKt.getGson()     // Catch: java.lang.RuntimeException -> L6f
            com.expedia.data.ShoppingStore$onRestoreState$$inlined$deserialize$2 r7 = new com.expedia.data.ShoppingStore$onRestoreState$$inlined$deserialize$2     // Catch: java.lang.RuntimeException -> L6f
            r7.<init>()     // Catch: java.lang.RuntimeException -> L6f
            java.lang.reflect.Type r7 = r7.getType()     // Catch: java.lang.RuntimeException -> L6f
            java.lang.Object r5 = r6.m53907m(r5, r7)     // Catch: java.lang.RuntimeException -> L6f
            goto L4e
        L4d:
            r5 = r4
        L4e:
            com.expedia.data.lodging.LodgingSearchParams r5 = (com.expedia.data.lodging.LodgingSearchParams) r5     // Catch: java.lang.RuntimeException -> L6f
            goto L70
        L51:
            if (r1 == 0) goto L6f
            java.lang.String r5 = r1.getString(r7)     // Catch: java.lang.RuntimeException -> L6f
            if (r5 == 0) goto L6b
            com.google.gson.e r6 = com.expedia.utils.GsonExtensionsKt.getGson()     // Catch: java.lang.RuntimeException -> L6f
            com.expedia.data.ShoppingStore$onRestoreState$$inlined$deserialize$1 r7 = new com.expedia.data.ShoppingStore$onRestoreState$$inlined$deserialize$1     // Catch: java.lang.RuntimeException -> L6f
            r7.<init>()     // Catch: java.lang.RuntimeException -> L6f
            java.lang.reflect.Type r7 = r7.getType()     // Catch: java.lang.RuntimeException -> L6f
            java.lang.Object r5 = r6.m53907m(r5, r7)     // Catch: java.lang.RuntimeException -> L6f
            goto L6c
        L6b:
            r5 = r4
        L6c:
            com.expedia.data.cars.CarUniversalSearchParams r5 = (com.expedia.data.cars.CarUniversalSearchParams) r5     // Catch: java.lang.RuntimeException -> L6f
            goto L70
        L6f:
            r5 = r4
        L70:
            com.expedia.bookings.platformfeatures.LineOfBusiness r6 = com.expedia.bookings.platformfeatures.LineOfBusiness.HOTELS
            if (r3 != r6) goto L95
            if (r1 == 0) goto L95
            java.lang.String r3 = "shopping_store_detail_params_key"
            java.lang.String r3 = r1.getString(r3)
            if (r3 == 0) goto L91
            com.google.gson.e r6 = com.expedia.utils.GsonExtensionsKt.getGson()
            com.expedia.data.ShoppingStore$onRestoreState$$inlined$deserialize$3 r7 = new com.expedia.data.ShoppingStore$onRestoreState$$inlined$deserialize$3
            r7.<init>()
            java.lang.reflect.Type r7 = r7.getType()
            java.lang.Object r3 = r6.m53907m(r3, r7)
            goto L92
        L91:
            r3 = r4
        L92:
            com.expedia.data.lodging.LodgingDetailParams r3 = (com.expedia.data.lodging.LodgingDetailParams) r3
            goto L96
        L95:
            r3 = r4
        L96:
            if (r5 != 0) goto Laa
            com.expedia.data.UniversalSearchParams r6 = new com.expedia.data.UniversalSearchParams
            r15 = 255(0xff, float:3.57E-43)
            r16 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r5 = r6
        Laa:
            r0._universalSearchParams = r5
            if (r3 != 0) goto Lb4
            com.expedia.data.UniversalDetailParams r3 = new com.expedia.data.UniversalDetailParams
            r5 = 3
            r3.<init>(r4, r4, r5, r4)
        Lb4:
            r0.universalDetailParams = r3
            if (r1 == 0) goto Lc0
            java.lang.String r3 = "shopping_store_shop_with_points_key"
            boolean r1 = r1.getBoolean(r3)
            goto Lc1
        Lc0:
            r1 = 0
        Lc1:
            r0.shopWithPoints = r1
            androidx.lifecycle.s0 r0 = r0.savedStateHandle
            r0.m18771e(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.data.ShoppingStore.onRestoreState():void");
    }

    @NotNull
    public final Bundle onSaveState(@NotNull LineOfBusiness lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        try {
            int i14 = WhenMappings.$EnumSwitchMapping$0[lob.ordinal()];
            if (i14 == 1) {
                Pair pairM122991a = TuplesKt.m122991a(KEY_SHOPPING_STORE_LOB, lob.name());
                Pair pairM122991a2 = TuplesKt.m122991a(KEY_SHOPPING_STORE_SHOP_WITH_POINTS, Boolean.valueOf(this.shopWithPoints));
                UniversalSearchParams universalSearchParams = get_universalSearchParams();
                return C33545c.m99648b(pairM122991a, pairM122991a2, universalSearchParams instanceof CarUniversalSearchParams ? new Pair(KEY_SHOPPING_STORE_SEARCH_PARAMS, GsonExtensionsKt.toJsonString(universalSearchParams)) : new Pair(KEY_SHOPPING_STORE_SEARCH_PARAMS, null));
            }
            if (i14 != 2) {
                return new Bundle();
            }
            Pair pairM122991a3 = TuplesKt.m122991a(KEY_SHOPPING_STORE_LOB, lob.name());
            Pair pairM122991a4 = TuplesKt.m122991a(KEY_SHOPPING_STORE_SHOP_WITH_POINTS, Boolean.valueOf(this.shopWithPoints));
            UniversalSearchParams universalSearchParams2 = get_universalSearchParams();
            Pair pair = universalSearchParams2 instanceof LodgingSearchParams ? new Pair(KEY_SHOPPING_STORE_SEARCH_PARAMS, GsonExtensionsKt.toJsonString(universalSearchParams2)) : new Pair(KEY_SHOPPING_STORE_SEARCH_PARAMS, null);
            UniversalDetailParams universalDetailParams = this.universalDetailParams;
            return C33545c.m99648b(pairM122991a3, pairM122991a4, pair, universalDetailParams instanceof LodgingDetailParams ? new Pair(KEY_SHOPPING_STORE_DETAIL_PARAMS, GsonExtensionsKt.toJsonString(universalDetailParams)) : new Pair(KEY_SHOPPING_STORE_DETAIL_PARAMS, null));
        } catch (RuntimeException unused) {
            return new Bundle();
        }
    }

    public final void registerOnSaveInstanceState(@NotNull final LineOfBusiness lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        this.savedStateHandle.m18778m(KEY_SHOPPING_STORE_SAVED_STATE_PROVIDER, new C78942c.c() { // from class: com.expedia.data.a
            @Override // p695w7.C78942c.c
            public final Bundle saveState() {
                return this.f51589a.onSaveState(lob);
            }
        });
    }

    @NotNull
    public final UniversalSearchParams setDefaultUniversalSearchParams(@NotNull LineOfBusiness lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        if (get_universalSearchParams().getStartDate() == null || get_universalSearchParams().getEndDate() == null) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[lob.ordinal()];
            this._universalSearchParams = i14 != 1 ? i14 != 2 ? UniversalSearchParamsKt.getDefaultSearchParams() : CarSearchParamsMapperKt.getDefaultLodgingSearchParams() : CarSearchParamsMapperKt.getDefaultCarSearchParams();
        }
        registerOnSaveInstanceState(lob);
        return get_universalSearchParams();
    }

    public final void setShopWithPoints(boolean z14) {
        this.shopWithPoints = z14;
    }

    public final void setUniversalDetailParams(@NotNull UniversalDetailParams universalDetailParams) {
        Intrinsics.checkNotNullParameter(universalDetailParams, "<set-?>");
        this.universalDetailParams = universalDetailParams;
    }

    public final void updateSearchParams(@NotNull UniversalSearchParams newSearchParams) {
        Intrinsics.checkNotNullParameter(newSearchParams, "newSearchParams");
        if (Intrinsics.m123810e(this._universalSearchParams, newSearchParams)) {
            return;
        }
        this._universalSearchParams = newSearchParams;
    }
}
