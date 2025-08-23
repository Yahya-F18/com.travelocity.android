package ix2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacAnalyticModels.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0006\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lix2/f;", "", "", "rawValue", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "b", "e", "Lix2/f$a;", "Lix2/f$b;", "Lix2/f$c;", "Lix2/f$d;", "Lix2/f$e;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix2.f */
/* loaded from: classes2.dex */
public abstract class AbstractC35723f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: VacAnalyticModels.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lix2/f$a;", "Lix2/f;", "", "name", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ix2.f$a, reason: from toString */
    public static final /* data */ class AttachmentFile extends AbstractC35723f {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachmentFile(@NotNull String name) {
            super("attachmentFile", null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachmentFile) && Intrinsics.m123810e(this.name, ((AttachmentFile) other).name);
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "AttachmentFile(name=" + this.name + ")";
        }
    }

    /* compiled from: VacAnalyticModels.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lix2/f$b;", "Lix2/f;", "", "", UrlParamsAndKeys.optionsParam, "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ix2.f$b, reason: from toString */
    public static final /* data */ class AttachmentOptions extends AbstractC35723f {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> options;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachmentOptions(@NotNull List<String> options) {
            super("ATTACHMENT_OPTIONS", null);
            Intrinsics.checkNotNullParameter(options, "options");
            this.options = options;
        }

        @NotNull
        /* renamed from: b */
        public final List<String> m106877b() {
            return this.options;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachmentOptions) && Intrinsics.m123810e(this.options, ((AttachmentOptions) other).options);
        }

        public int hashCode() {
            return this.options.hashCode();
        }

        @NotNull
        public String toString() {
            return "AttachmentOptions(options=" + this.options + ")";
        }
    }

    /* compiled from: VacAnalyticModels.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lix2/f$d;", "Lix2/f;", "", "Lix2/c;", "errors", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ix2.f$d, reason: from toString */
    public static final /* data */ class ErrorList extends AbstractC35723f {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Errors> errors;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorList(@NotNull List<Errors> errors) {
            super("errorList", null);
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.errors = errors;
        }

        @NotNull
        /* renamed from: b */
        public final List<Errors> m106881b() {
            return this.errors;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorList) && Intrinsics.m123810e(this.errors, ((ErrorList) other).errors);
        }

        public int hashCode() {
            return this.errors.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorList(errors=" + this.errors + ")";
        }
    }

    /* compiled from: VacAnalyticModels.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lix2/f$e;", "Lix2/f;", "", "componentElementText", "", "componentPosition", "componentItemCount", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ix2.f$e, reason: from toString */
    public static final /* data */ class QuickReply extends AbstractC35723f {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentElementText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Integer componentPosition;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Integer componentItemCount;

        public /* synthetic */ QuickReply(String str, Integer num, Integer num2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? null : num2);
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getComponentElementText() {
            return this.componentElementText;
        }

        /* renamed from: c, reason: from getter */
        public final Integer getComponentItemCount() {
            return this.componentItemCount;
        }

        /* renamed from: d, reason: from getter */
        public final Integer getComponentPosition() {
            return this.componentPosition;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickReply)) {
                return false;
            }
            QuickReply quickReply = (QuickReply) other;
            return Intrinsics.m123810e(this.componentElementText, quickReply.componentElementText) && Intrinsics.m123810e(this.componentPosition, quickReply.componentPosition) && Intrinsics.m123810e(this.componentItemCount, quickReply.componentItemCount);
        }

        public int hashCode() {
            int iHashCode = this.componentElementText.hashCode() * 31;
            Integer num = this.componentPosition;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.componentItemCount;
            return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QuickReply(componentElementText=" + this.componentElementText + ", componentPosition=" + this.componentPosition + ", componentItemCount=" + this.componentItemCount + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QuickReply(@NotNull String componentElementText, Integer num, Integer num2) {
            super("quickReply", null);
            Intrinsics.checkNotNullParameter(componentElementText, "componentElementText");
            this.componentElementText = componentElementText;
            this.componentPosition = num;
            this.componentItemCount = num2;
        }
    }

    public /* synthetic */ AbstractC35723f(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }

    /* compiled from: VacAnalyticModels.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u000f\"\u0004\b\u001c\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b\u0017\u0010&R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u000f\"\u0004\b\u001a\u0010\"¨\u0006*"}, m122960d2 = {"Lix2/f$c;", "Lix2/f;", "", "messageId", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, TextNodeElement.JSON_PROPERTY_TEXT, "componentName", "componentElementText", "", "componentItemCount", "componentPosition", "actionLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "getMessageId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getIndex", "d", "getText", "e", "getComponentName", PhoneLaunchActivity.TAG, "getComponentElementText", "(Ljava/lang/String;)V", "g", "Ljava/lang/Integer;", "getComponentItemCount", "()Ljava/lang/Integer;", "h", "i", "getActionLocation", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ix2.f$c, reason: from toString */
    public static final /* data */ class DcfCard extends AbstractC35723f {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String index;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String componentName;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public String componentElementText;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Integer componentItemCount;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final Integer componentPosition;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public String actionLocation;

        public /* synthetic */ DcfCard(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? "dynamicCard" : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : num, (i14 & 64) != 0 ? null : num2, (i14 & 128) != 0 ? null : str6);
        }

        /* renamed from: b, reason: from getter */
        public final Integer getComponentPosition() {
            return this.componentPosition;
        }

        /* renamed from: c */
        public final void m106879c(String str) {
            this.actionLocation = str;
        }

        /* renamed from: d */
        public final void m106880d(String str) {
            this.componentElementText = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DcfCard)) {
                return false;
            }
            DcfCard dcfCard = (DcfCard) other;
            return Intrinsics.m123810e(this.messageId, dcfCard.messageId) && Intrinsics.m123810e(this.index, dcfCard.index) && Intrinsics.m123810e(this.text, dcfCard.text) && Intrinsics.m123810e(this.componentName, dcfCard.componentName) && Intrinsics.m123810e(this.componentElementText, dcfCard.componentElementText) && Intrinsics.m123810e(this.componentItemCount, dcfCard.componentItemCount) && Intrinsics.m123810e(this.componentPosition, dcfCard.componentPosition) && Intrinsics.m123810e(this.actionLocation, dcfCard.actionLocation);
        }

        public int hashCode() {
            int iHashCode = ((this.messageId.hashCode() * 31) + this.index.hashCode()) * 31;
            String str = this.text;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.componentName;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.componentElementText;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.componentItemCount;
            int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.componentPosition;
            int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str4 = this.actionLocation;
            return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DcfCard(messageId=" + this.messageId + ", index=" + this.index + ", text=" + this.text + ", componentName=" + this.componentName + ", componentElementText=" + this.componentElementText + ", componentItemCount=" + this.componentItemCount + ", componentPosition=" + this.componentPosition + ", actionLocation=" + this.actionLocation + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DcfCard(@NotNull String messageId, @NotNull String index, String str, String str2, String str3, Integer num, Integer num2, String str4) {
            super("dcfCard", null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(index, "index");
            this.messageId = messageId;
            this.index = index;
            this.text = str;
            this.componentName = str2;
            this.componentElementText = str3;
            this.componentItemCount = num;
            this.componentPosition = num2;
            this.actionLocation = str4;
        }
    }

    public AbstractC35723f(String str) {
        this.rawValue = str;
    }
}
