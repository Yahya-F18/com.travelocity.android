package p358jt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.uh1;
import md0.v33;
import md0.vh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import p389kt.C41766s1;
import p389kt.C41784y1;
import p454nt.C56018m;
import qa.InterfaceC62145g;

/* compiled from: HelpCenterVirtualAgentQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007&'()*+#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006,"}, m122960d2 = {"Ljt/m;", "Lma/y0;", "Ljt/m$b;", "Lmd0/u40;", "context", "<init>", "(Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "d", "g", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jt.m, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class HelpCenterVirtualAgentQuery implements InterfaceC46510y0<Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f146188c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: HelpCenterVirtualAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljt/m$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.m$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m113960a() {
            return "query HelpCenterVirtualAgent($context: ContextInput!) { helpCenterPersonalization(context: $context) { virtualAgent { nativeWebVirtualAgent { entryPointButton { text icon { description id size spotLight theme title token withBackground } } vaWebUrl } } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: HelpCenterVirtualAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljt/m$b;", "Lma/y0$a;", "Ljt/m$d;", "helpCenterPersonalization", "<init>", "(Ljt/m$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljt/m$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljt/m$d;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.m$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final HelpCenterPersonalization helpCenterPersonalization;

        public Data(@NotNull HelpCenterPersonalization helpCenterPersonalization) {
            Intrinsics.checkNotNullParameter(helpCenterPersonalization, "helpCenterPersonalization");
            this.helpCenterPersonalization = helpCenterPersonalization;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HelpCenterPersonalization getHelpCenterPersonalization() {
            return this.helpCenterPersonalization;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.helpCenterPersonalization, ((Data) other).helpCenterPersonalization);
        }

        public int hashCode() {
            return this.helpCenterPersonalization.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(helpCenterPersonalization=" + this.helpCenterPersonalization + ")";
        }
    }

    /* compiled from: HelpCenterVirtualAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljt/m$c;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Ljt/m$e;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Ljt/m$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljt/m$e;", "()Ljt/m$e;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.m$c, reason: from toString */
    public static final /* data */ class EntryPointButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Icon icon;

        public EntryPointButton(String str, Icon icon) {
            this.text = str;
            this.icon = icon;
        }

        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntryPointButton)) {
                return false;
            }
            EntryPointButton entryPointButton = (EntryPointButton) other;
            return Intrinsics.m123810e(this.text, entryPointButton.text) && Intrinsics.m123810e(this.icon, entryPointButton.icon);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Icon icon = this.icon;
            return iHashCode + (icon != null ? icon.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EntryPointButton(text=" + this.text + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: HelpCenterVirtualAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljt/m$d;", "", "Ljt/m$g;", "virtualAgent", "<init>", "(Ljt/m$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljt/m$g;", "()Ljt/m$g;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.m$d, reason: from toString */
    public static final /* data */ class HelpCenterPersonalization {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final VirtualAgent virtualAgent;

        public HelpCenterPersonalization(@NotNull VirtualAgent virtualAgent) {
            Intrinsics.checkNotNullParameter(virtualAgent, "virtualAgent");
            this.virtualAgent = virtualAgent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VirtualAgent getVirtualAgent() {
            return this.virtualAgent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HelpCenterPersonalization) && Intrinsics.m123810e(this.virtualAgent, ((HelpCenterPersonalization) other).virtualAgent);
        }

        public int hashCode() {
            return this.virtualAgent.hashCode();
        }

        @NotNull
        public String toString() {
            return "HelpCenterPersonalization(virtualAgent=" + this.virtualAgent + ")";
        }
    }

    /* compiled from: HelpCenterVirtualAgentQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b%\u0010\u0012R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b&\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)¨\u0006*"}, m122960d2 = {"Ljt/m$e;", "", "", "description", "id", "Lmd0/uh1;", "size", "Lmd0/vh1;", "spotLight", "Lmd0/wh1;", "theme", "title", "token", "", "withBackground", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;Lmd0/vh1;Lmd0/wh1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/uh1;", "()Lmd0/uh1;", "d", "Lmd0/vh1;", "()Lmd0/vh1;", "e", "Lmd0/wh1;", "()Lmd0/wh1;", PhoneLaunchActivity.TAG, "g", "h", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.m$e, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final uh1 size;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final vh1 spotLight;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final wh1 theme;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final Boolean withBackground;

        public Icon(@NotNull String description, @NotNull String id4, uh1 uh1Var, vh1 vh1Var, wh1 wh1Var, String str, @NotNull String token, Boolean bool) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.description = description;
            this.id = id4;
            this.size = uh1Var;
            this.spotLight = vh1Var;
            this.theme = wh1Var;
            this.title = str;
            this.token = token;
            this.withBackground = bool;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        /* renamed from: d, reason: from getter */
        public final vh1 getSpotLight() {
            return this.spotLight;
        }

        /* renamed from: e, reason: from getter */
        public final wh1 getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.description, icon.description) && Intrinsics.m123810e(this.id, icon.id) && this.size == icon.size && this.spotLight == icon.spotLight && this.theme == icon.theme && Intrinsics.m123810e(this.title, icon.title) && Intrinsics.m123810e(this.token, icon.token) && Intrinsics.m123810e(this.withBackground, icon.withBackground);
        }

        /* renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* renamed from: h, reason: from getter */
        public final Boolean getWithBackground() {
            return this.withBackground;
        }

        public int hashCode() {
            int iHashCode = ((this.description.hashCode() * 31) + this.id.hashCode()) * 31;
            uh1 uh1Var = this.size;
            int iHashCode2 = (iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode())) * 31;
            vh1 vh1Var = this.spotLight;
            int iHashCode3 = (iHashCode2 + (vh1Var == null ? 0 : vh1Var.hashCode())) * 31;
            wh1 wh1Var = this.theme;
            int iHashCode4 = (iHashCode3 + (wh1Var == null ? 0 : wh1Var.hashCode())) * 31;
            String str = this.title;
            int iHashCode5 = (((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + this.token.hashCode()) * 31;
            Boolean bool = this.withBackground;
            return iHashCode5 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Icon(description=" + this.description + ", id=" + this.id + ", size=" + this.size + ", spotLight=" + this.spotLight + ", theme=" + this.theme + ", title=" + this.title + ", token=" + this.token + ", withBackground=" + this.withBackground + ")";
        }
    }

    /* compiled from: HelpCenterVirtualAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Ljt/m$f;", "", "Ljt/m$c;", "entryPointButton", "", "vaWebUrl", "<init>", "(Ljt/m$c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljt/m$c;", "()Ljt/m$c;", "b", "Ljava/lang/String;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.m$f, reason: from toString */
    public static final /* data */ class NativeWebVirtualAgent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final EntryPointButton entryPointButton;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String vaWebUrl;

        public NativeWebVirtualAgent(EntryPointButton entryPointButton, String str) {
            this.entryPointButton = entryPointButton;
            this.vaWebUrl = str;
        }

        /* renamed from: a, reason: from getter */
        public final EntryPointButton getEntryPointButton() {
            return this.entryPointButton;
        }

        /* renamed from: b, reason: from getter */
        public final String getVaWebUrl() {
            return this.vaWebUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NativeWebVirtualAgent)) {
                return false;
            }
            NativeWebVirtualAgent nativeWebVirtualAgent = (NativeWebVirtualAgent) other;
            return Intrinsics.m123810e(this.entryPointButton, nativeWebVirtualAgent.entryPointButton) && Intrinsics.m123810e(this.vaWebUrl, nativeWebVirtualAgent.vaWebUrl);
        }

        public int hashCode() {
            EntryPointButton entryPointButton = this.entryPointButton;
            int iHashCode = (entryPointButton == null ? 0 : entryPointButton.hashCode()) * 31;
            String str = this.vaWebUrl;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NativeWebVirtualAgent(entryPointButton=" + this.entryPointButton + ", vaWebUrl=" + this.vaWebUrl + ")";
        }
    }

    /* compiled from: HelpCenterVirtualAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljt/m$g;", "", "Ljt/m$f;", "nativeWebVirtualAgent", "<init>", "(Ljt/m$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljt/m$f;", "()Ljt/m$f;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.m$g, reason: from toString */
    public static final /* data */ class VirtualAgent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final NativeWebVirtualAgent nativeWebVirtualAgent;

        public VirtualAgent(@NotNull NativeWebVirtualAgent nativeWebVirtualAgent) {
            Intrinsics.checkNotNullParameter(nativeWebVirtualAgent, "nativeWebVirtualAgent");
            this.nativeWebVirtualAgent = nativeWebVirtualAgent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final NativeWebVirtualAgent getNativeWebVirtualAgent() {
            return this.nativeWebVirtualAgent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VirtualAgent) && Intrinsics.m123810e(this.nativeWebVirtualAgent, ((VirtualAgent) other).nativeWebVirtualAgent);
        }

        public int hashCode() {
            return this.nativeWebVirtualAgent.hashCode();
        }

        @NotNull
        public String toString() {
            return "VirtualAgent(nativeWebVirtualAgent=" + this.nativeWebVirtualAgent + ")";
        }
    }

    public HelpCenterVirtualAgentQuery(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C41766s1.f165894a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m113960a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HelpCenterVirtualAgentQuery) && Intrinsics.m123810e(this.context, ((HelpCenterVirtualAgentQuery) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "00a7f163b0be466cbe213b79821546e3e12b12a19066eb7911b9332a8d637218";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "HelpCenterVirtualAgent";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C56018m.f222413a.m174808a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C41784y1.f165944a.m131594a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "HelpCenterVirtualAgentQuery(context=" + this.context + ")";
    }
}
