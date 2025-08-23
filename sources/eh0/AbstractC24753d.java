package eh0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.google.gson.JsonParseException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumEventMeta.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \b2\u00020\u0001:\u0002\b\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0001\u000b¨\u0006\f"}, m122960d2 = {"Leh0/d;", "", "<init>", "()V", "Lcom/google/gson/m;", "b", "()Lcom/google/gson/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "type", "Leh0/d$b;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: eh0.d */
/* loaded from: classes17.dex */
public abstract class AbstractC24753d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: RumEventMeta.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\f¨\u0006\u0012"}, m122960d2 = {"Leh0/d$a;", "", "<init>", "()V", "", "jsonString", "Lbf0/a;", "internalLogger", "Leh0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lbf0/a;)Leh0/d;", "DOCUMENT_VERSION_KEY", "Ljava/lang/String;", "TYPE_KEY", "UNABLE_TO_PARSE_JSON_INTO_META", "UNKNOWN_RUM_EVENT_META_TYPE_ERROR", "VIEW_ID_KEY", "VIEW_TYPE_VALUE", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: eh0.d$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: RumEventMeta.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: eh0.d$a$a, reason: collision with other inner class name */
        public static final class C89661a extends Lambda implements Function0<String> {

            /* renamed from: d */
            public final /* synthetic */ String f88695d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89661a(String str) {
                super(0);
                this.f88695d = str;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String str = String.format(Locale.US, "Unknown RUM event meta type value [%s]", Arrays.copyOf(new Object[]{this.f88695d}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC24753d m73445a(@NotNull String jsonString, @NotNull InterfaceC6448a internalLogger) throws JsonParseException {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
            try {
                C19435m c19435mM53956k = C19436n.m53978d(jsonString).m53956k();
                String strMo53949o = c19435mM53956k.m53965D("type").mo53949o();
                if (!Intrinsics.m123810e(strMo53949o, "view")) {
                    InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new C89661a(strMo53949o), null, false, null, 56, null);
                    return null;
                }
                String viewId = c19435mM53956k.m53965D("viewId").mo53949o();
                long jMo53947m = c19435mM53956k.m53965D("documentVersion").mo53947m();
                Intrinsics.checkNotNullExpressionValue(viewId, "viewId");
                return new View(viewId, jMo53947m);
            } catch (ClassCastException e14) {
                throw new JsonParseException("Unable to parse json into RUM event meta", e14);
            } catch (IllegalStateException e15) {
                throw new JsonParseException("Unable to parse json into RUM event meta", e15);
            } catch (NullPointerException e16) {
                throw new JsonParseException("Unable to parse json into RUM event meta", e16);
            } catch (NumberFormatException e17) {
                throw new JsonParseException("Unable to parse json into RUM event meta", e17);
            }
        }

        public Companion() {
        }
    }

    /* compiled from: RumEventMeta.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001a\u0010\f¨\u0006\u001c"}, m122960d2 = {"Leh0/d$b;", "Leh0/d;", "", "viewId", "", "documentVersion", "<init>", "(Ljava/lang/String;J)V", "Lcom/google/gson/m;", "b", "()Lcom/google/gson/m;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "type", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: eh0.d$b, reason: from toString */
    public static final /* data */ class View extends AbstractC24753d {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long documentVersion;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public View(@NotNull String viewId, long j14) {
            super(null);
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            this.viewId = viewId;
            this.documentVersion = j14;
            this.type = "view";
        }

        @Override // eh0.AbstractC24753d
        @NotNull
        /* renamed from: a, reason: from getter */
        public String getType() {
            return this.type;
        }

        @Override // eh0.AbstractC24753d
        @NotNull
        /* renamed from: b */
        public C19435m mo73444b() {
            C19435m c19435mMo73444b = super.mo73444b();
            c19435mMo73444b.m53962A("viewId", this.viewId);
            c19435mMo73444b.m53975y("documentVersion", Long.valueOf(this.documentVersion));
            return c19435mMo73444b;
        }

        /* renamed from: c, reason: from getter */
        public final long getDocumentVersion() {
            return this.documentVersion;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof View)) {
                return false;
            }
            View view = (View) other;
            return Intrinsics.m123810e(this.viewId, view.viewId) && this.documentVersion == view.documentVersion;
        }

        public int hashCode() {
            return (this.viewId.hashCode() * 31) + Long.hashCode(this.documentVersion);
        }

        @NotNull
        public String toString() {
            return "View(viewId=" + this.viewId + ", documentVersion=" + this.documentVersion + ")";
        }
    }

    public /* synthetic */ AbstractC24753d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract String getType();

    @NotNull
    /* renamed from: b */
    public C19435m mo73444b() {
        C19435m c19435m = new C19435m();
        c19435m.m53962A("type", getType());
        return c19435m;
    }

    public AbstractC24753d() {
    }
}
