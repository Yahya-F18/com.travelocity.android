package jz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import kz2.UISPrimeMessage;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pj0.InterfaceC60321b;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66231i2;
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: UISPrimeAnalyticsEvent.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002\"%BS\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b%\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Ljz2/b;", "Lpj0/b;", "", "seen0", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, ProductTemplateFailureEventKeys.EVENT_TYPE, "Lkz2/a$c;", CarConstants.KEY_PAGE_IDENTITY, "", "Lkz2/a;", "uisPrimeMessages", "Lrw3/s2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkz2/a$c;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "g", "(Ljz2/b;Lqw3/d;Lpw3/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "e", "d", "Lkz2/a$c;", "()Lkz2/a$c;", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Companion", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* renamed from: jz2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class UISPrimeAnalyticsEvent implements InterfaceC60321b {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f148814f = 8;

    /* renamed from: g */
    @JvmField
    @NotNull
    public static final InterfaceC56343d<Object>[] f148815g = {null, null, null, null, new C66213f(UISPrimeMessage.a.f169000a)};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String referrerId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final UISPrimeMessage.PageIdentity pageIdentity;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<UISPrimeMessage> uisPrimeMessages;

    /* compiled from: UISPrimeAnalyticsEvent.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/eg/shareduicore/analytics/analyticsevents/UISPrimeAnalyticsEvent.$serializer", "Lrw3/n0;", "Ljz2/b;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Ljz2/b;)V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Ljz2/b;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @Deprecated
    /* renamed from: jz2.b$a */
    public /* synthetic */ class a implements InterfaceC66254n0<UISPrimeAnalyticsEvent> {

        /* renamed from: a */
        @NotNull
        public static final a f148821a;

        /* renamed from: b */
        public static final int f148822b;

        @NotNull
        private static final InterfaceC61517f descriptor;

        static {
            a aVar = new a();
            f148821a = aVar;
            f148822b = 8;
            C66231i2 c66231i2 = new C66231i2("com.eg.shareduicore.analytics.analyticsevents.UISPrimeAnalyticsEvent", aVar, 5);
            c66231i2.m207728p(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, false);
            c66231i2.m207728p(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, true);
            c66231i2.m207728p(ProductTemplateFailureEventKeys.EVENT_TYPE, false);
            c66231i2.m207728p(CarConstants.KEY_PAGE_IDENTITY, true);
            c66231i2.m207728p("uisPrimeMessages", true);
            descriptor = c66231i2;
        }

        @Override // nw3.InterfaceC56341c
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UISPrimeAnalyticsEvent deserialize(@NotNull InterfaceC63335e decoder) {
            int i14;
            String str;
            String str2;
            String str3;
            UISPrimeMessage.PageIdentity cVar;
            List list;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC61517f interfaceC61517f = descriptor;
            InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
            InterfaceC56343d[] interfaceC56343dArr = UISPrimeAnalyticsEvent.f148815g;
            String strMo196948s = null;
            if (interfaceC63333cMo196933c.mo196938i()) {
                String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                String str4 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, null);
                String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 2);
                UISPrimeMessage.PageIdentity cVar2 = (UISPrimeMessage.PageIdentity) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, UISPrimeMessage.PageIdentity.a.f169005a, null);
                list = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, interfaceC56343dArr[4], null);
                str = strMo196948s2;
                cVar = cVar2;
                str3 = strMo196948s3;
                i14 = 31;
                str2 = str4;
            } else {
                boolean z14 = true;
                int i15 = 0;
                String str5 = null;
                String strMo196948s4 = null;
                UISPrimeMessage.PageIdentity cVar3 = null;
                List list2 = null;
                while (z14) {
                    int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                    if (iMo196988E == -1) {
                        z14 = false;
                    } else if (iMo196988E == 0) {
                        strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                        i15 |= 1;
                    } else if (iMo196988E == 1) {
                        str5 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, str5);
                        i15 |= 2;
                    } else if (iMo196988E == 2) {
                        strMo196948s4 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 2);
                        i15 |= 4;
                    } else if (iMo196988E == 3) {
                        cVar3 = (UISPrimeMessage.PageIdentity) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, UISPrimeMessage.PageIdentity.a.f169005a, cVar3);
                        i15 |= 8;
                    } else {
                        if (iMo196988E != 4) {
                            throw new UnknownFieldException(iMo196988E);
                        }
                        list2 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, interfaceC56343dArr[4], list2);
                        i15 |= 16;
                    }
                }
                i14 = i15;
                str = strMo196948s;
                str2 = str5;
                str3 = strMo196948s4;
                cVar = cVar3;
                list = list2;
            }
            interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
            return new UISPrimeAnalyticsEvent(i14, str, str2, str3, cVar, list, null);
        }

        @Override // nw3.InterfaceC56356q
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull UISPrimeAnalyticsEvent value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC61517f interfaceC61517f = descriptor;
            InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
            UISPrimeAnalyticsEvent.m115180g(value, interfaceC63334dMo196965c, interfaceC61517f);
            interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
        }

        @Override // rw3.InterfaceC66254n0
        @NotNull
        public final InterfaceC56343d<?>[] childSerializers() {
            InterfaceC56343d[] interfaceC56343dArr = UISPrimeAnalyticsEvent.f148815g;
            C66302x2 c66302x2 = C66302x2.f265857a;
            return new InterfaceC56343d[]{c66302x2, C58471a.m182808u(c66302x2), c66302x2, C58471a.m182808u(UISPrimeMessage.PageIdentity.a.f169005a), C58471a.m182808u(interfaceC56343dArr[4])};
        }

        @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
        @NotNull
        public final InterfaceC61517f getDescriptor() {
            return descriptor;
        }

        @Override // rw3.InterfaceC66254n0
        @NotNull
        public InterfaceC56343d<?>[] typeParametersSerializers() {
            return InterfaceC66254n0.a.m207785a(this);
        }
    }

    /* compiled from: UISPrimeAnalyticsEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ljz2/b$b;", "", "<init>", "()V", "Lnw3/d;", "Ljz2/b;", "serializer", "()Lnw3/d;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz2.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC56343d<UISPrimeAnalyticsEvent> serializer() {
            return a.f148821a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ UISPrimeAnalyticsEvent(int i14, String str, String str2, String str3, UISPrimeMessage.PageIdentity cVar, List list, C66281s2 c66281s2) {
        if (5 != (i14 & 5)) {
            C66206d2.m207664a(i14, 5, a.f148821a.getDescriptor());
        }
        this.linkName = str;
        if ((i14 & 2) == 0) {
            this.referrerId = null;
        } else {
            this.referrerId = str2;
        }
        this.eventType = str3;
        if ((i14 & 8) == 0) {
            this.pageIdentity = null;
        } else {
            this.pageIdentity = cVar;
        }
        if ((i14 & 16) == 0) {
            this.uisPrimeMessages = C41063f.m123527n();
        } else {
            this.uisPrimeMessages = list;
        }
    }

    @JvmStatic
    /* renamed from: g */
    public static final /* synthetic */ void m115180g(UISPrimeAnalyticsEvent self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = f148815g;
        output.mo196984w(serialDesc, 0, self.linkName);
        if (output.mo196960F(serialDesc, 1) || self.referrerId != null) {
            output.mo196987z(serialDesc, 1, C66302x2.f265857a, self.referrerId);
        }
        output.mo196984w(serialDesc, 2, self.eventType);
        if (output.mo196960F(serialDesc, 3) || self.pageIdentity != null) {
            output.mo196987z(serialDesc, 3, UISPrimeMessage.PageIdentity.a.f169005a, self.pageIdentity);
        }
        if (!output.mo196960F(serialDesc, 4) && Intrinsics.m123810e(self.uisPrimeMessages, C41063f.m123527n())) {
            return;
        }
        output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.uisPrimeMessages);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    /* renamed from: d, reason: from getter */
    public final UISPrimeMessage.PageIdentity getPageIdentity() {
        return this.pageIdentity;
    }

    /* renamed from: e, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimeAnalyticsEvent)) {
            return false;
        }
        UISPrimeAnalyticsEvent uISPrimeAnalyticsEvent = (UISPrimeAnalyticsEvent) other;
        return Intrinsics.m123810e(this.linkName, uISPrimeAnalyticsEvent.linkName) && Intrinsics.m123810e(this.referrerId, uISPrimeAnalyticsEvent.referrerId) && Intrinsics.m123810e(this.eventType, uISPrimeAnalyticsEvent.eventType) && Intrinsics.m123810e(this.pageIdentity, uISPrimeAnalyticsEvent.pageIdentity) && Intrinsics.m123810e(this.uisPrimeMessages, uISPrimeAnalyticsEvent.uisPrimeMessages);
    }

    /* renamed from: f */
    public final List<UISPrimeMessage> m115185f() {
        return this.uisPrimeMessages;
    }

    public int hashCode() {
        int iHashCode = this.linkName.hashCode() * 31;
        String str = this.referrerId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eventType.hashCode()) * 31;
        UISPrimeMessage.PageIdentity cVar = this.pageIdentity;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        List<UISPrimeMessage> list = this.uisPrimeMessages;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UISPrimeAnalyticsEvent(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", eventType=" + this.eventType + ", pageIdentity=" + this.pageIdentity + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
    }
}
