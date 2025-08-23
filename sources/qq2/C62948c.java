package qq2;

import android.os.Parcel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mw3.InterfaceC53324a;
import org.jetbrains.annotations.NotNull;
import s72.UISPrimePageIdentity;

/* compiled from: UISPrimePageIdentityParcelable.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lqq2/c;", "Lmw3/a;", "Ls72/s;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Ls72/s;", "", "flags", "", "b", "(Ls72/s;Landroid/os/Parcel;I)V", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qq2.c */
/* loaded from: classes2.dex */
public final class C62948c implements InterfaceC53324a<UISPrimePageIdentity> {

    /* renamed from: a */
    @NotNull
    public static final C62948c f251076a = new C62948c();

    @NotNull
    /* renamed from: a */
    public UISPrimePageIdentity m195936a(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i14 = parcel.readInt();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        String string2 = parcel.readString();
        return new UISPrimePageIdentity(i14, string, string2 != null ? string2 : "");
    }

    /* renamed from: b */
    public void m195937b(UISPrimePageIdentity uISPrimePageIdentity, @NotNull Parcel parcel, int i14) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(uISPrimePageIdentity != null ? uISPrimePageIdentity.getFunnelLocation() : 0);
        parcel.writeString(uISPrimePageIdentity != null ? uISPrimePageIdentity.getLineOfBusiness() : null);
        parcel.writeString(uISPrimePageIdentity != null ? uISPrimePageIdentity.getPageIdentifier() : null);
    }
}
