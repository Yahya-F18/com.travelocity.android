package p320ii;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p350ji.C36658a;
import p350ji.C36661d;
import p432mi.C52267a;
import p737xe.UISignalSharedType;
import qa.InterfaceC62145g;

/* compiled from: OneKeyCashBurnToggleMutation.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004(+.&B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b+\u0010\fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b&\u0010-¨\u0006/"}, m122960d2 = {"Lii/a;", "Lma/q0;", "Lii/a$b;", "Lmd0/u40;", "context", "", "sessionId", "Lma/w0;", "appliedAmount", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ii.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class OneKeyCashBurnToggleMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f131723e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> appliedAmount;

    /* compiled from: OneKeyCashBurnToggleMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lii/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m103210a() {
            return "mutation OneKeyCashBurnToggleMutation($context: ContextInput!, $sessionId: String!, $appliedAmount: String) { oneKeyCashBurnToggle(context: $context, checkoutSessionId: $sessionId, appliedAmount: $appliedAmount) { success signals { __typename ...uISignalSharedType } } }  fragment graphQLPair on GraphQLPair { key value }  fragment uISignalSummary on UISignalSummary { description reasonUrn summary }  fragment uISignalPayloadSharedType on UISignalPayloadSharedType { metadata { __typename ...graphQLPair } publisherModule signalDetails { __typename ...uISignalSummary } signalUrn }  fragment uISignalSharedType on UISignalSharedType { topic payload { __typename ...uISignalPayloadSharedType } }";
        }

        public Companion() {
        }
    }

    /* compiled from: OneKeyCashBurnToggleMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lii/a$b;", "Lma/q0$a;", "Lii/a$c;", "oneKeyCashBurnToggle", "<init>", "(Lii/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lii/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lii/a$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyCashBurnToggle oneKeyCashBurnToggle;

        public Data(@NotNull OneKeyCashBurnToggle oneKeyCashBurnToggle) {
            Intrinsics.checkNotNullParameter(oneKeyCashBurnToggle, "oneKeyCashBurnToggle");
            this.oneKeyCashBurnToggle = oneKeyCashBurnToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyCashBurnToggle getOneKeyCashBurnToggle() {
            return this.oneKeyCashBurnToggle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.oneKeyCashBurnToggle, ((Data) other).oneKeyCashBurnToggle);
        }

        public int hashCode() {
            return this.oneKeyCashBurnToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(oneKeyCashBurnToggle=" + this.oneKeyCashBurnToggle + ")";
        }
    }

    /* compiled from: OneKeyCashBurnToggleMutation.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lii/a$c;", "", "", "success", "", "Lii/a$d;", "signals", "<init>", "(ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.a$c, reason: from toString */
    public static final /* data */ class OneKeyCashBurnToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean success;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Signal> signals;

        public OneKeyCashBurnToggle(boolean z14, @NotNull List<Signal> signals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            this.success = z14;
            this.signals = signals;
        }

        @NotNull
        /* renamed from: a */
        public final List<Signal> m103212a() {
            return this.signals;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OneKeyCashBurnToggle)) {
                return false;
            }
            OneKeyCashBurnToggle oneKeyCashBurnToggle = (OneKeyCashBurnToggle) other;
            return this.success == oneKeyCashBurnToggle.success && Intrinsics.m123810e(this.signals, oneKeyCashBurnToggle.signals);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.success) * 31) + this.signals.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKeyCashBurnToggle(success=" + this.success + ", signals=" + this.signals + ")";
        }
    }

    /* compiled from: OneKeyCashBurnToggleMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lii/a$d;", "", "", "__typename", "Lxe/r2;", "uISignalSharedType", "<init>", "(Ljava/lang/String;Lxe/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/r2;", "()Lxe/r2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ii.a$d, reason: from toString */
    public static final /* data */ class Signal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UISignalSharedType uISignalSharedType;

        public Signal(@NotNull String __typename, @NotNull UISignalSharedType uISignalSharedType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalSharedType, "uISignalSharedType");
            this.__typename = __typename;
            this.uISignalSharedType = uISignalSharedType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UISignalSharedType getUISignalSharedType() {
            return this.uISignalSharedType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Signal)) {
                return false;
            }
            Signal signal = (Signal) other;
            return Intrinsics.m123810e(this.__typename, signal.__typename) && Intrinsics.m123810e(this.uISignalSharedType, signal.uISignalSharedType);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uISignalSharedType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Signal(__typename=" + this.__typename + ", uISignalSharedType=" + this.uISignalSharedType + ")";
        }
    }

    public OneKeyCashBurnToggleMutation(@NotNull ContextInput context, @NotNull String sessionId, @NotNull AbstractC46506w0<String> appliedAmount) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(appliedAmount, "appliedAmount");
        this.context = context;
        this.sessionId = sessionId;
        this.appliedAmount = appliedAmount;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m103207a() {
        return this.appliedAmount;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36658a.f140798a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m103210a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyCashBurnToggleMutation)) {
            return false;
        }
        OneKeyCashBurnToggleMutation oneKeyCashBurnToggleMutation = (OneKeyCashBurnToggleMutation) other;
        return Intrinsics.m123810e(this.context, oneKeyCashBurnToggleMutation.context) && Intrinsics.m123810e(this.sessionId, oneKeyCashBurnToggleMutation.sessionId) && Intrinsics.m123810e(this.appliedAmount, oneKeyCashBurnToggleMutation.appliedAmount);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.appliedAmount.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c73ab4824cc85b93b623618531f522f6ddd876345e7355165f6e214cc1457548";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "OneKeyCashBurnToggleMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C52267a.f209238a.m164379a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36661d.f140807a.m109569a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "OneKeyCashBurnToggleMutation(context=" + this.context + ", sessionId=" + this.sessionId + ", appliedAmount=" + this.appliedAmount + ")";
    }

    public /* synthetic */ OneKeyCashBurnToggleMutation(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
