package com.salesforce.marketingcloud.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MCKeep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;

@MCKeep
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003J\u0019\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0015\u001a\u00020\u000fHÖ\u0001J\u0019\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000fHÖ\u0001R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u0006\u0010\u0005¨\u0006 "}, m122960d2 = {"Lcom/salesforce/marketingcloud/analytics/PiCart;", "Landroid/os/Parcelable;", "", "Lcom/salesforce/marketingcloud/analytics/PiCartItem;", "-deprecated_cartItems", "()Ljava/util/List;", "cartItems", "Lorg/json/JSONArray;", "-toJson", "()Lorg/json/JSONArray;", "toJson", "component1", "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Ljava/util/List;", "<init>", "(Ljava/util/List;)V", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0})
@SourceDebugExtension
/* loaded from: classes11.dex */
public final /* data */ class PiCart implements Parcelable {

    @NotNull
    private final List<PiCartItem> cartItems;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<PiCart> CREATOR = new C20068b();

    /* renamed from: com.salesforce.marketingcloud.analytics.PiCart$a, reason: from kotlin metadata */
    public static final class Companion {
        private Companion() {
        }

        @Deprecated
        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final PiCart m57591a(@NotNull List<PiCartItem> cartItems) {
            Intrinsics.checkNotNullParameter(cartItems, "cartItems");
            return new PiCart(cartItems);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.PiCart$b */
    public static final class C20068b implements Parcelable.Creator<PiCart> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PiCart createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(PiCartItem.CREATOR.createFromParcel(parcel));
            }
            return new PiCart(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PiCart[] newArray(int i14) {
            return new PiCart[i14];
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.PiCart$c */
    public static final class C20069c extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final C20069c f68229a = new C20069c();

        public C20069c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to convert List<PiCartItem> into JSONArray for PiCart payload.";
        }
    }

    public PiCart(@NotNull List<PiCartItem> cartItems) {
        Intrinsics.checkNotNullParameter(cartItems, "cartItems");
        this.cartItems = cartItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PiCart copy$default(PiCart piCart, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = piCart.cartItems;
        }
        return piCart.copy(list);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final PiCart create(@NotNull List<PiCartItem> list) {
        return INSTANCE.m57591a(list);
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_cartItems, reason: not valid java name */
    public final List<PiCartItem> m280123deprecated_cartItems() {
        return this.cartItems;
    }

    @JvmName
    @NotNull
    /* renamed from: -toJson, reason: not valid java name */
    public final JSONArray m280124toJson() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<T> it = this.cartItems.iterator();
            while (it.hasNext()) {
                jSONArray.put(((PiCartItem) it.next()).m280129toJson());
            }
            return jSONArray;
        } catch (JSONException e14) {
            C20144g c20144g = C20144g.f68663a;
            String TAG = AnalyticsManager.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            c20144g.m57944b(TAG, e14, C20069c.f68229a);
            return jSONArray;
        }
    }

    @JvmName
    @NotNull
    public final List<PiCartItem> cartItems() {
        return this.cartItems;
    }

    @NotNull
    public final List<PiCartItem> component1() {
        return this.cartItems;
    }

    @NotNull
    public final PiCart copy(@NotNull List<PiCartItem> cartItems) {
        Intrinsics.checkNotNullParameter(cartItems, "cartItems");
        return new PiCart(cartItems);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PiCart) && Intrinsics.m123810e(this.cartItems, ((PiCart) other).cartItems);
    }

    public int hashCode() {
        return this.cartItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "PiCart(cartItems=" + this.cartItems + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        List<PiCartItem> list = this.cartItems;
        parcel.writeInt(list.size());
        Iterator<PiCartItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, flags);
        }
    }
}
