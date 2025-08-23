package td0;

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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import ud0.C75473a;
import ud0.C75476d;
import vd0.UpdatedFops;
import xd0.C82464a;
import yd0.C85239a0;
import yd0.ContextInput;
import yd0.PaymentUpdateFOPRequestInput;

/* compiled from: AndroidSecureFieldsUpdateFOPMutation.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004&),-B!\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006."}, m122960d2 = {"Ltd0/a;", "Lma/q0;", "Ltd0/a$b;", "Lma/w0;", "Lyd0/h;", "context", "Lyd0/r0;", "updateFopRequest", "<init>", "(Lma/w0;Lyd0/r0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lyd0/r0;", "()Lyd0/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: td0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AndroidSecureFieldsUpdateFOPMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ContextInput> context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PaymentUpdateFOPRequestInput updateFopRequest;

    /* compiled from: AndroidSecureFieldsUpdateFOPMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ltd0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m225320a() {
            return "mutation AndroidSecureFieldsUpdateFOP($context: ContextInput, $updateFopRequest: PaymentUpdateFOPRequestInput!) { updateFops(context: $context, updateFopRequest: $updateFopRequest) { updatedFops { __typename ...updatedFops } } }  fragment mark on Mark { __typename description token markSize: size }  fragment updatedFops on PaymentFOP { contextualInfo { binSpec { brand cardLogo { __typename ...mark } issuerCountry } } paymentOption { paymentMethod } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidSecureFieldsUpdateFOPMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltd0/a$b;", "Lma/q0$a;", "Ltd0/a$c;", "updateFops", "<init>", "(Ltd0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltd0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltd0/a$c;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpdateFops updateFops;

        public Data(@NotNull UpdateFops updateFops) {
            Intrinsics.checkNotNullParameter(updateFops, "updateFops");
            this.updateFops = updateFops;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpdateFops getUpdateFops() {
            return this.updateFops;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.updateFops, ((Data) other).updateFops);
        }

        public int hashCode() {
            return this.updateFops.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(updateFops=" + this.updateFops + ")";
        }
    }

    /* compiled from: AndroidSecureFieldsUpdateFOPMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltd0/a$c;", "", "", "Ltd0/a$d;", "updatedFops", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td0.a$c, reason: from toString */
    public static final /* data */ class UpdateFops {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UpdatedFop> updatedFops;

        public UpdateFops(@NotNull List<UpdatedFop> updatedFops) {
            Intrinsics.checkNotNullParameter(updatedFops, "updatedFops");
            this.updatedFops = updatedFops;
        }

        @NotNull
        /* renamed from: a */
        public final List<UpdatedFop> m225322a() {
            return this.updatedFops;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateFops) && Intrinsics.m123810e(this.updatedFops, ((UpdateFops) other).updatedFops);
        }

        public int hashCode() {
            return this.updatedFops.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateFops(updatedFops=" + this.updatedFops + ")";
        }
    }

    /* compiled from: AndroidSecureFieldsUpdateFOPMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltd0/a$d;", "", "", "__typename", "Lvd0/e0;", "updatedFops", "<init>", "(Ljava/lang/String;Lvd0/e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lvd0/e0;", "()Lvd0/e0;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td0.a$d, reason: from toString */
    public static final /* data */ class UpdatedFop {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpdatedFops updatedFops;

        public UpdatedFop(@NotNull String __typename, @NotNull UpdatedFops updatedFops) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(updatedFops, "updatedFops");
            this.__typename = __typename;
            this.updatedFops = updatedFops;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpdatedFops getUpdatedFops() {
            return this.updatedFops;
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
            if (!(other instanceof UpdatedFop)) {
                return false;
            }
            UpdatedFop updatedFop = (UpdatedFop) other;
            return Intrinsics.m123810e(this.__typename, updatedFop.__typename) && Intrinsics.m123810e(this.updatedFops, updatedFop.updatedFops);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.updatedFops.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdatedFop(__typename=" + this.__typename + ", updatedFops=" + this.updatedFops + ")";
        }
    }

    public AndroidSecureFieldsUpdateFOPMutation(@NotNull AbstractC46506w0<ContextInput> context, @NotNull PaymentUpdateFOPRequestInput updateFopRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updateFopRequest, "updateFopRequest");
        this.context = context;
        this.updateFopRequest = updateFopRequest;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ContextInput> m225318a() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C75473a.f305643a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PaymentUpdateFOPRequestInput getUpdateFopRequest() {
        return this.updateFopRequest;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m225320a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidSecureFieldsUpdateFOPMutation)) {
            return false;
        }
        AndroidSecureFieldsUpdateFOPMutation androidSecureFieldsUpdateFOPMutation = (AndroidSecureFieldsUpdateFOPMutation) other;
        return Intrinsics.m123810e(this.context, androidSecureFieldsUpdateFOPMutation.context) && Intrinsics.m123810e(this.updateFopRequest, androidSecureFieldsUpdateFOPMutation.updateFopRequest);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.updateFopRequest.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "57de99c198b2a72b4e55ced6411b1eef544f4f7aeda7974dde7526e40345fdd2";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AndroidSecureFieldsUpdateFOP";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", C85239a0.INSTANCE.m267936a()).m146486e(C82464a.f340407a.m260489a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C75476d.f305649a.m236648a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidSecureFieldsUpdateFOPMutation(context=" + this.context + ", updateFopRequest=" + this.updateFopRequest + ")";
    }
}
