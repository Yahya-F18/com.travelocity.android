package kz2;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.C66206d2;
import rw3.C66231i2;
import rw3.C66281s2;
import rw3.C66296w0;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: UISPrimeMessage.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0003\u0011\u001b\u001dB/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014¨\u0006\u001f"}, m122960d2 = {"Lkz2/a;", "", "", "seen0", "", UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, "Lrw3/s2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkz2/a;Lqw3/d;Lpw3/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Companion", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* renamed from: kz2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class UISPrimeMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String messageContent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String schemaName;

    /* compiled from: UISPrimeMessage.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/eg/shareduicore/analytics/analyticsmodels/UISPrimeMessage.$serializer", "Lrw3/n0;", "Lkz2/a;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Lkz2/a;)V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Lkz2/a;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @Deprecated
    /* renamed from: kz2.a$a */
    public /* synthetic */ class a implements InterfaceC66254n0<UISPrimeMessage> {

        /* renamed from: a */
        @NotNull
        public static final a f169000a;

        /* renamed from: b */
        public static final int f169001b;

        @NotNull
        private static final InterfaceC61517f descriptor;

        static {
            a aVar = new a();
            f169000a = aVar;
            f169001b = 8;
            C66231i2 c66231i2 = new C66231i2("com.eg.shareduicore.analytics.analyticsmodels.UISPrimeMessage", aVar, 2);
            c66231i2.m207728p(UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, false);
            c66231i2.m207728p(UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, false);
            descriptor = c66231i2;
        }

        @Override // nw3.InterfaceC56341c
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UISPrimeMessage deserialize(@NotNull InterfaceC63335e decoder) {
            String strMo196948s;
            String strMo196948s2;
            int i14;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC61517f interfaceC61517f = descriptor;
            InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
            C66281s2 c66281s2 = null;
            if (interfaceC63333cMo196933c.mo196938i()) {
                strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 1);
                i14 = 3;
            } else {
                boolean z14 = true;
                int i15 = 0;
                strMo196948s = null;
                String strMo196948s3 = null;
                while (z14) {
                    int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                    if (iMo196988E == -1) {
                        z14 = false;
                    } else if (iMo196988E == 0) {
                        strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                        i15 |= 1;
                    } else {
                        if (iMo196988E != 1) {
                            throw new UnknownFieldException(iMo196988E);
                        }
                        strMo196948s3 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 1);
                        i15 |= 2;
                    }
                }
                strMo196948s2 = strMo196948s3;
                i14 = i15;
            }
            interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
            return new UISPrimeMessage(i14, strMo196948s, strMo196948s2, c66281s2);
        }

        @Override // nw3.InterfaceC56356q
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull UISPrimeMessage value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC61517f interfaceC61517f = descriptor;
            InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
            UISPrimeMessage.m133895c(value, interfaceC63334dMo196965c, interfaceC61517f);
            interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
        }

        @Override // rw3.InterfaceC66254n0
        @NotNull
        public final InterfaceC56343d<?>[] childSerializers() {
            C66302x2 c66302x2 = C66302x2.f265857a;
            return new InterfaceC56343d[]{c66302x2, c66302x2};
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

    /* compiled from: UISPrimeMessage.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lkz2/a$b;", "", "<init>", "()V", "Lnw3/d;", "Lkz2/a;", "serializer", "()Lnw3/d;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kz2.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC56343d<UISPrimeMessage> serializer() {
            return a.f169000a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: UISPrimeMessage.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\u0012\u001eB7\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u0015¨\u0006$"}, m122960d2 = {"Lkz2/a$c;", "", "", "seen0", "", CarConstants.KEY_PAGE_IDENTIFIER, CarConstants.KEY_FUNNEL_LOCATION, CarConstants.KEY_LINE_OF_BUSINESS, "Lrw3/s2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;ILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkz2/a$c;Lqw3/d;Lpw3/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPageIdentifier", "b", "I", "getFunnelLocation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getLineOfBusiness", "Companion", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    /* renamed from: kz2.a$c, reason: from toString */
    public static final /* data */ class PageIdentity {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageIdentifier;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int funnelLocation;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String lineOfBusiness;

        /* compiled from: UISPrimeMessage.kt */
        @Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/eg/shareduicore/analytics/analyticsmodels/UISPrimeMessage.PageIdentity.$serializer", "Lrw3/n0;", "Lkz2/a$c;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Lkz2/a$c;)V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Lkz2/a$c;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @Deprecated
        /* renamed from: kz2.a$c$a */
        public /* synthetic */ class a implements InterfaceC66254n0<PageIdentity> {

            /* renamed from: a */
            @NotNull
            public static final a f169005a;

            /* renamed from: b */
            public static final int f169006b;

            @NotNull
            private static final InterfaceC61517f descriptor;

            static {
                a aVar = new a();
                f169005a = aVar;
                f169006b = 8;
                C66231i2 c66231i2 = new C66231i2("com.eg.shareduicore.analytics.analyticsmodels.UISPrimeMessage.PageIdentity", aVar, 3);
                c66231i2.m207728p(CarConstants.KEY_PAGE_IDENTIFIER, false);
                c66231i2.m207728p(CarConstants.KEY_FUNNEL_LOCATION, false);
                c66231i2.m207728p(CarConstants.KEY_LINE_OF_BUSINESS, false);
                descriptor = c66231i2;
            }

            @Override // nw3.InterfaceC56341c
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PageIdentity deserialize(@NotNull InterfaceC63335e decoder) {
                String strMo196948s;
                String strMo196948s2;
                int i14;
                int i15;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC61517f interfaceC61517f = descriptor;
                InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
                if (interfaceC63333cMo196933c.mo196938i()) {
                    strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                    int iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 1);
                    strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 2);
                    i14 = iMo196924B;
                    i15 = 7;
                } else {
                    strMo196948s = null;
                    String strMo196948s3 = null;
                    boolean z14 = true;
                    int iMo196924B2 = 0;
                    int i16 = 0;
                    while (z14) {
                        int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                        if (iMo196988E == -1) {
                            z14 = false;
                        } else if (iMo196988E == 0) {
                            strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                            i16 |= 1;
                        } else if (iMo196988E == 1) {
                            iMo196924B2 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 1);
                            i16 |= 2;
                        } else {
                            if (iMo196988E != 2) {
                                throw new UnknownFieldException(iMo196988E);
                            }
                            strMo196948s3 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 2);
                            i16 |= 4;
                        }
                    }
                    strMo196948s2 = strMo196948s3;
                    i14 = iMo196924B2;
                    i15 = i16;
                }
                String str = strMo196948s;
                interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
                return new PageIdentity(i15, str, i14, strMo196948s2, null);
            }

            @Override // nw3.InterfaceC56356q
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull PageIdentity value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC61517f interfaceC61517f = descriptor;
                InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
                PageIdentity.m133900a(value, interfaceC63334dMo196965c, interfaceC61517f);
                interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
            }

            @Override // rw3.InterfaceC66254n0
            @NotNull
            public final InterfaceC56343d<?>[] childSerializers() {
                C66302x2 c66302x2 = C66302x2.f265857a;
                return new InterfaceC56343d[]{c66302x2, C66296w0.f265848a, c66302x2};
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

        /* compiled from: UISPrimeMessage.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lkz2/a$c$b;", "", "<init>", "()V", "Lnw3/d;", "Lkz2/a$c;", "serializer", "()Lnw3/d;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: kz2.a$c$b, reason: from kotlin metadata */
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final InterfaceC56343d<PageIdentity> serializer() {
                return a.f169005a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ PageIdentity(int i14, String str, int i15, String str2, C66281s2 c66281s2) {
            if (7 != (i14 & 7)) {
                C66206d2.m207664a(i14, 7, a.f169005a.getDescriptor());
            }
            this.pageIdentifier = str;
            this.funnelLocation = i15;
            this.lineOfBusiness = str2;
        }

        @JvmStatic
        /* renamed from: a */
        public static final /* synthetic */ void m133900a(PageIdentity self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            output.mo196984w(serialDesc, 0, self.pageIdentifier);
            output.mo196971j(serialDesc, 1, self.funnelLocation);
            output.mo196984w(serialDesc, 2, self.lineOfBusiness);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageIdentity)) {
                return false;
            }
            PageIdentity pageIdentity = (PageIdentity) other;
            return Intrinsics.m123810e(this.pageIdentifier, pageIdentity.pageIdentifier) && this.funnelLocation == pageIdentity.funnelLocation && Intrinsics.m123810e(this.lineOfBusiness, pageIdentity.lineOfBusiness);
        }

        public int hashCode() {
            return (((this.pageIdentifier.hashCode() * 31) + Integer.hashCode(this.funnelLocation)) * 31) + this.lineOfBusiness.hashCode();
        }

        @NotNull
        public String toString() {
            return "PageIdentity(pageIdentifier=" + this.pageIdentifier + ", funnelLocation=" + this.funnelLocation + ", lineOfBusiness=" + this.lineOfBusiness + ")";
        }
    }

    public /* synthetic */ UISPrimeMessage(int i14, String str, String str2, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, a.f169000a.getDescriptor());
        }
        this.messageContent = str;
        this.schemaName = str2;
    }

    @JvmStatic
    /* renamed from: c */
    public static final /* synthetic */ void m133895c(UISPrimeMessage self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.messageContent);
        output.mo196984w(serialDesc, 1, self.schemaName);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getMessageContent() {
        return this.messageContent;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSchemaName() {
        return this.schemaName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimeMessage)) {
            return false;
        }
        UISPrimeMessage uISPrimeMessage = (UISPrimeMessage) other;
        return Intrinsics.m123810e(this.messageContent, uISPrimeMessage.messageContent) && Intrinsics.m123810e(this.schemaName, uISPrimeMessage.schemaName);
    }

    public int hashCode() {
        return (this.messageContent.hashCode() * 31) + this.schemaName.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISPrimeMessage(messageContent=" + this.messageContent + ", schemaName=" + this.schemaName + ")";
    }
}
