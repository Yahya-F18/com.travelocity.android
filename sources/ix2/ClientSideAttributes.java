package ix2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacAnalyticModels.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJH\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lix2/b;", "", "Lix2/e;", "headerType", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "Lix2/f;", "clientPayload", "messageId", "<init>", "(Lix2/e;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lix2/e;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lix2/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lix2/e;", "getHeaderType", "()Lix2/e;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", "()Ljava/util/Map;", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ClientSideAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC35722e headerType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Map<String, AbstractC35723f> clientPayload;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String messageId;

    public ClientSideAttributes() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ ClientSideAttributes m106866b(ClientSideAttributes clientSideAttributes, EnumC35722e enumC35722e, String str, Map map, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC35722e = clientSideAttributes.headerType;
        }
        if ((i14 & 2) != 0) {
            str = clientSideAttributes.eventType;
        }
        if ((i14 & 4) != 0) {
            map = clientSideAttributes.clientPayload;
        }
        if ((i14 & 8) != 0) {
            str2 = clientSideAttributes.messageId;
        }
        return clientSideAttributes.m106867a(enumC35722e, str, map, str2);
    }

    @NotNull
    /* renamed from: a */
    public final ClientSideAttributes m106867a(@NotNull EnumC35722e headerType, @NotNull String eventType, Map<String, ? extends AbstractC35723f> clientPayload, String messageId) {
        Intrinsics.checkNotNullParameter(headerType, "headerType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new ClientSideAttributes(headerType, eventType, clientPayload, messageId);
    }

    /* renamed from: c */
    public final Map<String, AbstractC35723f> m106868c() {
        return this.clientPayload;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* renamed from: e, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientSideAttributes)) {
            return false;
        }
        ClientSideAttributes clientSideAttributes = (ClientSideAttributes) other;
        return this.headerType == clientSideAttributes.headerType && Intrinsics.m123810e(this.eventType, clientSideAttributes.eventType) && Intrinsics.m123810e(this.clientPayload, clientSideAttributes.clientPayload) && Intrinsics.m123810e(this.messageId, clientSideAttributes.messageId);
    }

    public int hashCode() {
        int iHashCode = ((this.headerType.hashCode() * 31) + this.eventType.hashCode()) * 31;
        Map<String, AbstractC35723f> map = this.clientPayload;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.messageId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClientSideAttributes(headerType=" + this.headerType + ", eventType=" + this.eventType + ", clientPayload=" + this.clientPayload + ", messageId=" + this.messageId + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClientSideAttributes(@NotNull EnumC35722e headerType, @NotNull String eventType, Map<String, ? extends AbstractC35723f> map, String str) {
        Intrinsics.checkNotNullParameter(headerType, "headerType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.headerType = headerType;
        this.eventType = eventType;
        this.clientPayload = map;
        this.messageId = str;
    }

    public /* synthetic */ ClientSideAttributes(EnumC35722e enumC35722e, String str, Map map, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC35722e.f136754e : enumC35722e, (i14 & 2) != 0 ? "" : str, (i14 & 4) != 0 ? null : map, (i14 & 8) != 0 ? null : str2);
    }
}
