package la;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46484l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheDumpProviderContext.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014BG\u0012>\u0010\b\u001a:\u00126\u00124\u0012\u0004\u0012\u00020\u0004\u0012*\u0012(\u0012\u0004\u0012\u00020\u0004\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u00050\u00030\u00030\u0002¢\u0006\u0004\b\t\u0010\nRO\u0010\b\u001a:\u00126\u00124\u0012\u0004\u0012\u00020\u0004\u0012*\u0012(\u0012\u0004\u0012\u00020\u0004\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u00050\u00030\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m122960d2 = {"Lla/e;", "Lma/l0$b;", "Lkotlin/Function0;", "", "", "Lkotlin/Pair;", "", "", "cacheDumpProvider", "<init>", "(Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function0;", "getCacheDumpProvider", "()Lkotlin/jvm/functions/Function0;", "Lma/l0$c;", "getKey", "()Lma/l0$c;", Element.JSON_PROPERTY_KEY, "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: la.e */
/* loaded from: classes12.dex */
public final class C43327e implements InterfaceC46484l0.b {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Map<String, Map<String, Pair<Integer, Map<String, Object>>>>> cacheDumpProvider;

    /* compiled from: CacheDumpProviderContext.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lla/e$a;", "Lma/l0$c;", "Lla/e;", "<init>", "()V", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: la.e$a, reason: from kotlin metadata */
    public static final class Companion implements InterfaceC46484l0.c<C43327e> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C43327e(@NotNull Function0<? extends Map<String, ? extends Map<String, ? extends Pair<Integer, ? extends Map<String, ? extends Object>>>>> cacheDumpProvider) {
        Intrinsics.checkNotNullParameter(cacheDumpProvider, "cacheDumpProvider");
        this.cacheDumpProvider = cacheDumpProvider;
    }

    @Override // ma.InterfaceC46484l0.b
    @NotNull
    public InterfaceC46484l0.c<?> getKey() {
        return INSTANCE;
    }
}
