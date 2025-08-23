package qq2;

import android.os.Parcel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import mw3.InterfaceC53324a;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideAnalyticsParcelable.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lqq2/a;", "Lmw3/a;", "Lke/l;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lke/l;", "", "flags", "", "b", "(Lke/l;Landroid/os/Parcel;I)V", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qq2.a */
/* loaded from: classes2.dex */
public final class C62946a implements InterfaceC53324a<ClientSideAnalytics> {

    /* renamed from: a */
    @NotNull
    public static final C62946a f251075a = new C62946a();

    @NotNull
    /* renamed from: a */
    public ClientSideAnalytics m195930a(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String strValueOf = String.valueOf(parcel.readString());
        String strValueOf2 = String.valueOf(parcel.readString());
        String string = parcel.readString();
        return new ClientSideAnalytics(strValueOf2, strValueOf, string != null ? vr0.INSTANCE.m161354b(string) : null);
    }

    /* renamed from: b */
    public void m195931b(ClientSideAnalytics clientSideAnalytics, @NotNull Parcel parcel, int i14) {
        vr0 eventType;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String strName = null;
        parcel.writeString(clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null);
        parcel.writeString(clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null);
        if (clientSideAnalytics != null && (eventType = clientSideAnalytics.getEventType()) != null) {
            strName = eventType.name();
        }
        parcel.writeString(strName);
    }
}
