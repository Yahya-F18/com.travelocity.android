package ns1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tr1.C74043a;
import tz2.InterfaceC74589u;

/* compiled from: ConversationDetailsViewModelFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lns1/n;", "Landroidx/lifecycle/g1$d;", "La03/j;", "viewModel", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Ltr1/a;", "analytics", "Ltz2/u;", "telemetryProvider", "<init>", "(La03/j;Ljava/lang/String;Ltr1/a;Ltz2/u;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "La03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Ltr1/a;", "e", "Ltz2/u;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ns1.n */
/* loaded from: classes18.dex */
public final class C55994n extends C4095g1.d {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0083j viewModel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String conversationId;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C74043a analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    public C55994n(@NotNull C0083j viewModel, @NotNull String conversationId, @NotNull C74043a analytics, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.viewModel = viewModel;
        this.conversationId = conversationId;
        this.analytics = analytics;
        this.telemetryProvider = telemetryProvider;
    }

    @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C55993m(this.viewModel, this.conversationId, this.analytics, this.telemetryProvider);
    }
}
