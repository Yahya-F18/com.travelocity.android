package f12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Option.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJP\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b\u001c\u0010%¨\u0006&"}, m122960d2 = {"Lf12/b;", "", "", "id", TextNodeElement.JSON_PROPERTY_TEXT, "", "selected", "selectionEnabled", "Lf12/c;", "status", "Lke/l;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLf12/c;Lke/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;ZZLf12/c;Lke/l;)Lf12/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "e", "()Z", PhoneLaunchActivity.TAG, "Lf12/c;", "g", "()Lf12/c;", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f12.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Option {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean selected;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean selectionEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final InterfaceC26255c status;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    public Option(@NotNull String id4, @NotNull String text, boolean z14, boolean z15, InterfaceC26255c interfaceC26255c, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = id4;
        this.text = text;
        this.selected = z14;
        this.selectionEnabled = z15;
        this.status = interfaceC26255c;
        this.analytics = clientSideAnalytics;
    }

    /* renamed from: b */
    public static /* synthetic */ Option m77923b(Option option, String str, String str2, boolean z14, boolean z15, InterfaceC26255c interfaceC26255c, ClientSideAnalytics clientSideAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = option.id;
        }
        if ((i14 & 2) != 0) {
            str2 = option.text;
        }
        if ((i14 & 4) != 0) {
            z14 = option.selected;
        }
        if ((i14 & 8) != 0) {
            z15 = option.selectionEnabled;
        }
        if ((i14 & 16) != 0) {
            interfaceC26255c = option.status;
        }
        if ((i14 & 32) != 0) {
            clientSideAnalytics = option.analytics;
        }
        InterfaceC26255c interfaceC26255c2 = interfaceC26255c;
        ClientSideAnalytics clientSideAnalytics2 = clientSideAnalytics;
        return option.m77924a(str, str2, z14, z15, interfaceC26255c2, clientSideAnalytics2);
    }

    @NotNull
    /* renamed from: a */
    public final Option m77924a(@NotNull String id4, @NotNull String text, boolean selected, boolean selectionEnabled, InterfaceC26255c status, ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        return new Option(id4, text, selected, selectionEnabled, status, analytics);
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Option)) {
            return false;
        }
        Option option = (Option) other;
        return Intrinsics.m123810e(this.id, option.id) && Intrinsics.m123810e(this.text, option.text) && this.selected == option.selected && this.selectionEnabled == option.selectionEnabled && Intrinsics.m123810e(this.status, option.status) && Intrinsics.m123810e(this.analytics, option.analytics);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getSelectionEnabled() {
        return this.selectionEnabled;
    }

    /* renamed from: g, reason: from getter */
    public final InterfaceC26255c getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.selectionEnabled)) * 31;
        InterfaceC26255c interfaceC26255c = this.status;
        int iHashCode2 = (iHashCode + (interfaceC26255c == null ? 0 : interfaceC26255c.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Option(id=" + this.id + ", text=" + this.text + ", selected=" + this.selected + ", selectionEnabled=" + this.selectionEnabled + ", status=" + this.status + ", analytics=" + this.analytics + ")";
    }
}
