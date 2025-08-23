package jy2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import px2.InterfaceC61538a;
import si2.C68779c;
import vx2.ChatOptions;

/* compiled from: RomieViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljy2/b;", "Landroidx/lifecycle/g1$d;", "Lpx2/a;", "conversationDataSource", "Lvx2/j;", "chatOptions", "Lsi2/c;", "networkStateMonitor", "<init>", "(Lpx2/a;Lvx2/j;Lsi2/c;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Lpx2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvx2/j;", "d", "Lsi2/c;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jy2.b */
/* loaded from: classes2.dex */
public final class C38441b extends C4095g1.d {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61538a conversationDataSource;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ChatOptions chatOptions;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C68779c networkStateMonitor;

    public C38441b(@NotNull InterfaceC61538a conversationDataSource, @NotNull ChatOptions chatOptions, @NotNull C68779c networkStateMonitor) {
        Intrinsics.checkNotNullParameter(conversationDataSource, "conversationDataSource");
        Intrinsics.checkNotNullParameter(chatOptions, "chatOptions");
        Intrinsics.checkNotNullParameter(networkStateMonitor, "networkStateMonitor");
        this.conversationDataSource = conversationDataSource;
        this.chatOptions = chatOptions;
        this.networkStateMonitor = networkStateMonitor;
    }

    @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C38440a(this.conversationDataSource, this.chatOptions, this.networkStateMonitor);
    }
}
