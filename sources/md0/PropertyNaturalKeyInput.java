package md0;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyNaturalKeyInput.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u0002\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0006\u0010\u0015\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b+\u0010*R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b,\u0010'R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b3\u0010'R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b4\u0010'R%\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u00028\u0006¢\u0006\f\n\u0004\b5\u0010&\u001a\u0004\b2\u0010'R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b6\u0010&\u001a\u0004\b5\u0010'R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b6\u0010'R\u0017\u0010\u0015\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b8\u0010.\u001a\u0004\b7\u0010\u001fR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b9\u0010&\u001a\u0004\b8\u0010'R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00108\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<R\u0017\u0010\u0019\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b=\u0010.\u001a\u0004\b9\u0010\u001fR\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00028\u0006¢\u0006\f\n\u0004\b3\u0010&\u001a\u0004\b=\u0010'¨\u0006>"}, m122960d2 = {"Lmd0/t13;", "", "Lma/w0;", "Lmd0/ou;", "businessModelType", "Lmd0/fc0;", "checkIn", "checkOut", "", "homeCountryCode", "id", "Lmd0/ax1;", "inventoryType", "", "isMember", "membershipLevel", "", "", "memberTiers", "noCreditCard", "petsIncluded", "ratePlanId", "ratePlanType", "Lmd0/u23;", ShareLogConstants.ROOMS, "roomTypeId", "Lmd0/jc3;", "shoppingPath", "<init>", "(Lma/w0;Lmd0/fc0;Lmd0/fc0;Lma/w0;Ljava/lang/String;Lmd0/ax1;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Ljava/util/List;Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/fc0;", "()Lmd0/fc0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lmd0/ax1;", "()Lmd0/ax1;", "g", "p", "h", "i", "j", "k", "l", "m", "n", "Ljava/util/List;", "()Ljava/util/List;", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.t13, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PropertyNaturalKeyInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC49735ou> businessModelType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateInput checkIn;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateInput checkOut;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> homeCountryCode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ax1 inventoryType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isMember;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> membershipLevel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<Integer>> memberTiers;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> noCreditCard;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> petsIncluded;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String ratePlanId;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> ratePlanType;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PropertyRoomInput> rooms;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String roomTypeId;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<jc3> shoppingPath;

    /* JADX WARN: Multi-variable type inference failed */
    public PropertyNaturalKeyInput(@NotNull AbstractC46506w0<? extends EnumC49735ou> businessModelType, @NotNull DateInput checkIn, @NotNull DateInput checkOut, @NotNull AbstractC46506w0<String> homeCountryCode, @NotNull String id4, @NotNull ax1 inventoryType, @NotNull AbstractC46506w0<Boolean> isMember, @NotNull AbstractC46506w0<String> membershipLevel, @NotNull AbstractC46506w0<? extends List<Integer>> memberTiers, @NotNull AbstractC46506w0<Boolean> noCreditCard, @NotNull AbstractC46506w0<Boolean> petsIncluded, @NotNull String ratePlanId, @NotNull AbstractC46506w0<String> ratePlanType, @NotNull List<PropertyRoomInput> rooms, @NotNull String roomTypeId, @NotNull AbstractC46506w0<? extends jc3> shoppingPath) {
        Intrinsics.checkNotNullParameter(businessModelType, "businessModelType");
        Intrinsics.checkNotNullParameter(checkIn, "checkIn");
        Intrinsics.checkNotNullParameter(checkOut, "checkOut");
        Intrinsics.checkNotNullParameter(homeCountryCode, "homeCountryCode");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(inventoryType, "inventoryType");
        Intrinsics.checkNotNullParameter(isMember, "isMember");
        Intrinsics.checkNotNullParameter(membershipLevel, "membershipLevel");
        Intrinsics.checkNotNullParameter(memberTiers, "memberTiers");
        Intrinsics.checkNotNullParameter(noCreditCard, "noCreditCard");
        Intrinsics.checkNotNullParameter(petsIncluded, "petsIncluded");
        Intrinsics.checkNotNullParameter(ratePlanId, "ratePlanId");
        Intrinsics.checkNotNullParameter(ratePlanType, "ratePlanType");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        Intrinsics.checkNotNullParameter(roomTypeId, "roomTypeId");
        Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
        this.businessModelType = businessModelType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.homeCountryCode = homeCountryCode;
        this.id = id4;
        this.inventoryType = inventoryType;
        this.isMember = isMember;
        this.membershipLevel = membershipLevel;
        this.memberTiers = memberTiers;
        this.noCreditCard = noCreditCard;
        this.petsIncluded = petsIncluded;
        this.ratePlanId = ratePlanId;
        this.ratePlanType = ratePlanType;
        this.rooms = rooms;
        this.roomTypeId = roomTypeId;
        this.shoppingPath = shoppingPath;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<EnumC49735ou> m158332a() {
        return this.businessModelType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DateInput getCheckIn() {
        return this.checkIn;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DateInput getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m158335d() {
        return this.homeCountryCode;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyNaturalKeyInput)) {
            return false;
        }
        PropertyNaturalKeyInput propertyNaturalKeyInput = (PropertyNaturalKeyInput) other;
        return Intrinsics.m123810e(this.businessModelType, propertyNaturalKeyInput.businessModelType) && Intrinsics.m123810e(this.checkIn, propertyNaturalKeyInput.checkIn) && Intrinsics.m123810e(this.checkOut, propertyNaturalKeyInput.checkOut) && Intrinsics.m123810e(this.homeCountryCode, propertyNaturalKeyInput.homeCountryCode) && Intrinsics.m123810e(this.id, propertyNaturalKeyInput.id) && this.inventoryType == propertyNaturalKeyInput.inventoryType && Intrinsics.m123810e(this.isMember, propertyNaturalKeyInput.isMember) && Intrinsics.m123810e(this.membershipLevel, propertyNaturalKeyInput.membershipLevel) && Intrinsics.m123810e(this.memberTiers, propertyNaturalKeyInput.memberTiers) && Intrinsics.m123810e(this.noCreditCard, propertyNaturalKeyInput.noCreditCard) && Intrinsics.m123810e(this.petsIncluded, propertyNaturalKeyInput.petsIncluded) && Intrinsics.m123810e(this.ratePlanId, propertyNaturalKeyInput.ratePlanId) && Intrinsics.m123810e(this.ratePlanType, propertyNaturalKeyInput.ratePlanType) && Intrinsics.m123810e(this.rooms, propertyNaturalKeyInput.rooms) && Intrinsics.m123810e(this.roomTypeId, propertyNaturalKeyInput.roomTypeId) && Intrinsics.m123810e(this.shoppingPath, propertyNaturalKeyInput.shoppingPath);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ax1 getInventoryType() {
        return this.inventoryType;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<List<Integer>> m158338g() {
        return this.memberTiers;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m158339h() {
        return this.membershipLevel;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.businessModelType.hashCode() * 31) + this.checkIn.hashCode()) * 31) + this.checkOut.hashCode()) * 31) + this.homeCountryCode.hashCode()) * 31) + this.id.hashCode()) * 31) + this.inventoryType.hashCode()) * 31) + this.isMember.hashCode()) * 31) + this.membershipLevel.hashCode()) * 31) + this.memberTiers.hashCode()) * 31) + this.noCreditCard.hashCode()) * 31) + this.petsIncluded.hashCode()) * 31) + this.ratePlanId.hashCode()) * 31) + this.ratePlanType.hashCode()) * 31) + this.rooms.hashCode()) * 31) + this.roomTypeId.hashCode()) * 31) + this.shoppingPath.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<Boolean> m158340i() {
        return this.noCreditCard;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<Boolean> m158341j() {
        return this.petsIncluded;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getRatePlanId() {
        return this.ratePlanId;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<String> m158343l() {
        return this.ratePlanType;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getRoomTypeId() {
        return this.roomTypeId;
    }

    @NotNull
    /* renamed from: n */
    public final List<PropertyRoomInput> m158345n() {
        return this.rooms;
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC46506w0<jc3> m158346o() {
        return this.shoppingPath;
    }

    @NotNull
    /* renamed from: p */
    public final AbstractC46506w0<Boolean> m158347p() {
        return this.isMember;
    }

    @NotNull
    public String toString() {
        return "PropertyNaturalKeyInput(businessModelType=" + this.businessModelType + ", checkIn=" + this.checkIn + ", checkOut=" + this.checkOut + ", homeCountryCode=" + this.homeCountryCode + ", id=" + this.id + ", inventoryType=" + this.inventoryType + ", isMember=" + this.isMember + ", membershipLevel=" + this.membershipLevel + ", memberTiers=" + this.memberTiers + ", noCreditCard=" + this.noCreditCard + ", petsIncluded=" + this.petsIncluded + ", ratePlanId=" + this.ratePlanId + ", ratePlanType=" + this.ratePlanType + ", rooms=" + this.rooms + ", roomTypeId=" + this.roomTypeId + ", shoppingPath=" + this.shoppingPath + ")";
    }

    public /* synthetic */ PropertyNaturalKeyInput(AbstractC46506w0 abstractC46506w0, DateInput dateInput, DateInput dateInput2, AbstractC46506w0 abstractC46506w02, String str, ax1 ax1Var, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, String str2, AbstractC46506w0 abstractC46506w08, List list, String str3, AbstractC46506w0 abstractC46506w09, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, dateInput, dateInput2, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, str, ax1Var, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, str2, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, list, str3, (i14 & 32768) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09);
    }
}
