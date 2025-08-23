package jz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.Event;
import java.lang.annotation.Annotation;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.UnknownFieldException;
import nw3.C56347h;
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
import rw3.C66231i2;
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: ClickStreamAnalyticsEvent.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\u001d\u001fB/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010\u0015¨\u0006$"}, m122960d2 = {"Ljz2/a;", "Lpj0/b;", "", "seen0", "Lcom/eg/clickstream/Event;", "event", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "Lrw3/s2;", "serializationConstructorMarker", "<init>", "(ILcom/eg/clickstream/Event;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "d", "(Ljz2/a;Lqw3/d;Lpw3/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/clickstream/Event;", "b", "()Lcom/eg/clickstream/Event;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Companion", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* renamed from: jz2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ClickStreamAnalyticsEvent implements InterfaceC60321b {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f148808c = 8;

    /* renamed from: d */
    @JvmField
    @NotNull
    public static final InterfaceC56343d<Object>[] f148809d = {new C56347h(Reflection.m123839c(Event.class), new Annotation[0]), null};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Event event;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String serverPayload;

    /* compiled from: ClickStreamAnalyticsEvent.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/eg/shareduicore/analytics/analyticsevents/ClickStreamAnalyticsEvent.$serializer", "Lrw3/n0;", "Ljz2/a;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Ljz2/a;)V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Ljz2/a;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @Deprecated
    /* renamed from: jz2.a$a */
    public /* synthetic */ class a implements InterfaceC66254n0<ClickStreamAnalyticsEvent> {

        /* renamed from: a */
        @NotNull
        public static final a f148812a;

        /* renamed from: b */
        public static final int f148813b;

        @NotNull
        private static final InterfaceC61517f descriptor;

        static {
            a aVar = new a();
            f148812a = aVar;
            f148813b = 8;
            C66231i2 c66231i2 = new C66231i2("com.eg.shareduicore.analytics.analyticsevents.ClickStreamAnalyticsEvent", aVar, 2);
            c66231i2.m207728p("event", false);
            c66231i2.m207728p(ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, true);
            descriptor = c66231i2;
        }

        @Override // nw3.InterfaceC56341c
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClickStreamAnalyticsEvent deserialize(@NotNull InterfaceC63335e decoder) {
            Event event;
            String str;
            int i14;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC61517f interfaceC61517f = descriptor;
            InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
            InterfaceC56343d[] interfaceC56343dArr = ClickStreamAnalyticsEvent.f148809d;
            C66281s2 c66281s2 = null;
            if (interfaceC63333cMo196933c.mo196938i()) {
                event = (Event) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
                str = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, null);
                i14 = 3;
            } else {
                boolean z14 = true;
                int i15 = 0;
                Event event2 = null;
                String str2 = null;
                while (z14) {
                    int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                    if (iMo196988E == -1) {
                        z14 = false;
                    } else if (iMo196988E == 0) {
                        event2 = (Event) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], event2);
                        i15 |= 1;
                    } else {
                        if (iMo196988E != 1) {
                            throw new UnknownFieldException(iMo196988E);
                        }
                        str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, str2);
                        i15 |= 2;
                    }
                }
                event = event2;
                str = str2;
                i14 = i15;
            }
            interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
            return new ClickStreamAnalyticsEvent(i14, event, str, c66281s2);
        }

        @Override // nw3.InterfaceC56356q
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull ClickStreamAnalyticsEvent value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC61517f interfaceC61517f = descriptor;
            InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
            ClickStreamAnalyticsEvent.m115174d(value, interfaceC63334dMo196965c, interfaceC61517f);
            interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
        }

        @Override // rw3.InterfaceC66254n0
        @NotNull
        public final InterfaceC56343d<?>[] childSerializers() {
            return new InterfaceC56343d[]{ClickStreamAnalyticsEvent.f148809d[0], C58471a.m182808u(C66302x2.f265857a)};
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

    /* compiled from: ClickStreamAnalyticsEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ljz2/a$b;", "", "<init>", "()V", "Lnw3/d;", "Ljz2/a;", "serializer", "()Lnw3/d;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz2.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ClickStreamAnalyticsEvent> serializer() {
            return a.f148812a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ClickStreamAnalyticsEvent(int i14, Event event, String str, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, a.f148812a.getDescriptor());
        }
        this.event = event;
        if ((i14 & 2) == 0) {
            this.serverPayload = null;
        } else {
            this.serverPayload = str;
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final /* synthetic */ void m115174d(ClickStreamAnalyticsEvent self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196976o(serialDesc, 0, f148809d[0], self.event);
        if (!output.mo196960F(serialDesc, 1) && self.serverPayload == null) {
            return;
        }
        output.mo196987z(serialDesc, 1, C66302x2.f265857a, self.serverPayload);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    /* renamed from: c, reason: from getter */
    public final String getServerPayload() {
        return this.serverPayload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClickStreamAnalyticsEvent)) {
            return false;
        }
        ClickStreamAnalyticsEvent clickStreamAnalyticsEvent = (ClickStreamAnalyticsEvent) other;
        return Intrinsics.m123810e(this.event, clickStreamAnalyticsEvent.event) && Intrinsics.m123810e(this.serverPayload, clickStreamAnalyticsEvent.serverPayload);
    }

    public int hashCode() {
        int iHashCode = this.event.hashCode() * 31;
        String str = this.serverPayload;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ClickStreamAnalyticsEvent(event=" + this.event + ", serverPayload=" + this.serverPayload + ")";
    }
}
