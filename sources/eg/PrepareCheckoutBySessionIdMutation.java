package eg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import gg.PrepareCheckoutResponse;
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
import md0.CheckoutOptionInput;
import md0.ContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p241fg.C27171o3;
import p241fg.C27181q3;
import p318ig.C34211f;
import qa.InterfaceC62145g;

/* compiled from: PrepareCheckoutBySessionIdMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-(B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010\u000eR%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b(\u0010/¨\u00061"}, m122960d2 = {"Leg/f;", "Lma/q0;", "Leg/f$b;", "Lmd0/u40;", "context", "", "multiItemSessionId", "Lma/w0;", "", "Lmd0/i00;", "checkoutOptions", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eg.f, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PrepareCheckoutBySessionIdMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String multiItemSessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CheckoutOptionInput>> checkoutOptions;

    /* compiled from: PrepareCheckoutBySessionIdMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Leg/f$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m73347a() {
            return "mutation prepareCheckoutBySessionId($context: ContextInput!, $multiItemSessionId: String!, $checkoutOptions: [CheckoutOptionInput!]) { prepareCheckoutBySessionId(context: $context, multiItemSessionId: $multiItemSessionId, checkoutOptions: $checkoutOptions) { __typename ...prepareCheckoutResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment mishopUIDialogFooterButton on MishopUIDialogFooterButton { analytics { __typename ...clientSideAnalytics } text }  fragment prepareCheckoutResponse on PrepareCheckoutResponse { checkoutUrl failureReason { __typename ... on CheckoutFailureReason { failureDialog { content { elements { __typename ... on MishopUIDialogErrorElement { primary { text } secondaries { text } } } } footer { buttons { __typename ... on MishopUIDialogHomeButton { __typename ...mishopUIDialogFooterButton } ... on MishopUIDialogRetryButton { __typename ...mishopUIDialogFooterButton } } } } } } tripId }";
        }

        public Companion() {
        }
    }

    /* compiled from: PrepareCheckoutBySessionIdMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Leg/f$b;", "Lma/q0$a;", "Leg/f$c;", "prepareCheckoutBySessionId", "<init>", "(Leg/f$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Leg/f$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Leg/f$c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.f$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrepareCheckoutBySessionId prepareCheckoutBySessionId;

        public Data(@NotNull PrepareCheckoutBySessionId prepareCheckoutBySessionId) {
            Intrinsics.checkNotNullParameter(prepareCheckoutBySessionId, "prepareCheckoutBySessionId");
            this.prepareCheckoutBySessionId = prepareCheckoutBySessionId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PrepareCheckoutBySessionId getPrepareCheckoutBySessionId() {
            return this.prepareCheckoutBySessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.prepareCheckoutBySessionId, ((Data) other).prepareCheckoutBySessionId);
        }

        public int hashCode() {
            return this.prepareCheckoutBySessionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(prepareCheckoutBySessionId=" + this.prepareCheckoutBySessionId + ")";
        }
    }

    /* compiled from: PrepareCheckoutBySessionIdMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Leg/f$c;", "", "", "__typename", "Lgg/p0;", "prepareCheckoutResponse", "<init>", "(Ljava/lang/String;Lgg/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgg/p0;", "()Lgg/p0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eg.f$c, reason: from toString */
    public static final /* data */ class PrepareCheckoutBySessionId {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrepareCheckoutResponse prepareCheckoutResponse;

        public PrepareCheckoutBySessionId(@NotNull String __typename, @NotNull PrepareCheckoutResponse prepareCheckoutResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(prepareCheckoutResponse, "prepareCheckoutResponse");
            this.__typename = __typename;
            this.prepareCheckoutResponse = prepareCheckoutResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PrepareCheckoutResponse getPrepareCheckoutResponse() {
            return this.prepareCheckoutResponse;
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
            if (!(other instanceof PrepareCheckoutBySessionId)) {
                return false;
            }
            PrepareCheckoutBySessionId prepareCheckoutBySessionId = (PrepareCheckoutBySessionId) other;
            return Intrinsics.m123810e(this.__typename, prepareCheckoutBySessionId.__typename) && Intrinsics.m123810e(this.prepareCheckoutResponse, prepareCheckoutBySessionId.prepareCheckoutResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.prepareCheckoutResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrepareCheckoutBySessionId(__typename=" + this.__typename + ", prepareCheckoutResponse=" + this.prepareCheckoutResponse + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrepareCheckoutBySessionIdMutation(@NotNull ContextInput context, @NotNull String multiItemSessionId, @NotNull AbstractC46506w0<? extends List<CheckoutOptionInput>> checkoutOptions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        Intrinsics.checkNotNullParameter(checkoutOptions, "checkoutOptions");
        this.context = context;
        this.multiItemSessionId = multiItemSessionId;
        this.checkoutOptions = checkoutOptions;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<CheckoutOptionInput>> m73344a() {
        return this.checkoutOptions;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C27171o3.f99524a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMultiItemSessionId() {
        return this.multiItemSessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m73347a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareCheckoutBySessionIdMutation)) {
            return false;
        }
        PrepareCheckoutBySessionIdMutation prepareCheckoutBySessionIdMutation = (PrepareCheckoutBySessionIdMutation) other;
        return Intrinsics.m123810e(this.context, prepareCheckoutBySessionIdMutation.context) && Intrinsics.m123810e(this.multiItemSessionId, prepareCheckoutBySessionIdMutation.multiItemSessionId) && Intrinsics.m123810e(this.checkoutOptions, prepareCheckoutBySessionIdMutation.checkoutOptions);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.multiItemSessionId.hashCode()) * 31) + this.checkoutOptions.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "a92cca12c2f86c409342478e60b0749cabe67238a325ed918c745ad886cf767e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "prepareCheckoutBySessionId";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C34211f.f130021a.m101929a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C27181q3.f99544a.m80613a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PrepareCheckoutBySessionIdMutation(context=" + this.context + ", multiItemSessionId=" + this.multiItemSessionId + ", checkoutOptions=" + this.checkoutOptions + ")";
    }
}
