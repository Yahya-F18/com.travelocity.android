package ng1;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46503v;
import md0.ef1;
import md0.k30;
import md0.l20;
import md0.m20;
import md0.sd2;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpdateConversationStateMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lng1/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__updateConversationState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ng1.h */
/* loaded from: classes17.dex */
public final class C55065h {

    /* renamed from: a */
    @NotNull
    public static final C55065h f217878a = new C55065h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __updateConversationState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f217881d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46499t.a("operationStatus", C46503v.m146498b(k30.INSTANCE.m152513a())).m146484c(), new C46499t.a("state", C46503v.m146498b(m20.INSTANCE.m153610a())).m146484c());
        __updateConversationState = listM123530q;
        C46499t.a aVar = new C46499t.a("updateConversationState", C46503v.m146498b(l20.INSTANCE.m153037a()));
        sd2.Companion companion = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m157694O4()).m146463b(new C46464b0("author")).m146462a(), new C46491p.a(companion.m157700P4()).m146463b(new C46464b0("authorChannel")).m146462a(), new C46491p.a(companion.m157706Q4()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m157712R4()).m146463b(new C46464b0(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG)).m146462a(), new C46491p.a(companion.m157718S4()).m146463b(new C46464b0("sentDateTime")).m146462a())).m146486e(listM123530q).m146484c());
        f217881d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m171310a() {
        return __root;
    }
}
