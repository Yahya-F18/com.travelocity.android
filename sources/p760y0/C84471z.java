package p760y0;

import androidx.collection.AbstractC1774q0;
import androidx.collection.C1762k0;
import androidx.collection.C1768n0;
import androidx.collection.C1770o0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3052e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C53412b;
import kotlin.C53476o1;
import kotlin.C53493s2;
import kotlin.C76896e1;
import kotlin.InterfaceC53408a0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p500p0.C59142f;

/* compiled from: SnapshotStateObserver.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001*B0\u0012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\t\u0010\nJA\u0010\u000f\u001a\u00020\u0004\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00028\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\u0015\u001a\u00020\u00042!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00130\u0002¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u001d\u0010\u001f\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J-\u0010(\u001a\u00020'\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b(\u0010)R5\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R(\u00100\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010,j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R,\u00108\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001d\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0004048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010+R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020'0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00102R\u0018\u0010F\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010ER\u0016\u0010I\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010H¨\u0006J"}, m122960d2 = {"Ly0/z;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "onChangedExecutor", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "T", "scope", "onValueChangedForScope", "block", "o", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "k", "(Ljava/lang/Object;)V", "", "predicate", "l", "s", "()V", "t", "j", "m", "()Z", "r", "", "set", "i", "(Ljava/util/Set;)V", "p", "()Ljava/util/Set;", "", "q", "()Ljava/lang/Void;", "onChanged", "Ly0/z$a;", "n", "(Lkotlin/jvm/functions/Function1;)Ly0/z$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/AtomicReference;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingChanges", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "sendingNotifications", "Lkotlin/Function2;", "Ly0/k;", "d", "Lkotlin/jvm/functions/Function2;", "applyObserver", "e", "readObserver", "Lp0/b;", PhoneLaunchActivity.TAG, "Lp0/b;", "observedScopeMaps", "Ly0/f;", "g", "Ly0/f;", "applyUnsubscribe", "h", "isPaused", "Ly0/z$a;", "currentMap", "", "J", "currentMapThreadId", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.z */
/* loaded from: classes.dex */
public final class C84471z {

    /* renamed from: k */
    public static final int f348094k = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Function0<Unit>, Unit> onChangedExecutor;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean sendingNotifications;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC84444f applyUnsubscribe;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isPaused;

    /* renamed from: i, reason: from kotlin metadata */
    public a currentMap;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<Object> pendingChanges = new AtomicReference<>(null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function2<Set<? extends Object>, AbstractC84454k, Unit> applyObserver = new b();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<Object, Unit> readObserver = new c();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C59138b<a> observedScopeMaps = new C59138b<>(new a[16], 0);

    /* renamed from: j, reason: from kotlin metadata */
    public long currentMapThreadId = -1;

    /* compiled from: SnapshotStateObserver.kt */
    @Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ7\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0010\u0010\tJ0\u0010\u0015\u001a\u00020\u00032!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00130\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00032\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010\u0019J5\u0010(\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b*\u0010\tJ\u001f\u0010+\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b+\u0010,R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0018\u0010%\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00103R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00105R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00107R&\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010&098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010=R\u001e\u0010A\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010@R\u0017\u0010F\u001a\u00020B8\u0006¢\u0006\f\n\u0004\b\u000e\u0010C\u001a\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00105R$\u0010H\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00107R<\u0010L\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00010Ij\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0001`J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010K¨\u0006M"}, m122960d2 = {"Ly0/z$a;", "", "Lkotlin/Function1;", "", "onChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "value", "k", "(Ljava/lang/Object;)V", "scope", "readObserver", "Lkotlin/Function0;", "block", "i", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "e", "Lkotlin/ParameterName;", "name", "", "predicate", "n", "g", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "", "changes", "j", "(Ljava/util/Set;)Z", "Landroidx/compose/runtime/e;", "derivedState", "o", "(Landroidx/compose/runtime/e;)V", "h", "", "currentToken", "currentScope", "Landroidx/collection/k0;", "recordedValues", "l", "(Ljava/lang/Object;ILjava/lang/Object;Landroidx/collection/k0;)V", "d", "m", "(Ljava/lang/Object;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "Landroidx/collection/k0;", "currentScopeReads", "I", "Lp0/f;", "Lp0/f;", "valueToScopes", "Landroidx/collection/n0;", "Landroidx/collection/n0;", "scopeToValues", "Landroidx/collection/o0;", "Landroidx/collection/o0;", "invalidated", "Lp0/b;", "Lp0/b;", "statesToReread", "Ln0/a0;", "Ln0/a0;", "getDerivedStateObserver", "()Ln0/a0;", "derivedStateObserver", "deriveStateScopeCount", "dependencyToDerivedStates", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "recordedDerivedStateValues", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y0.z$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Function1<Object, Unit> onChanged;

        /* renamed from: b, reason: from kotlin metadata */
        public Object currentScope;

        /* renamed from: c, reason: from kotlin metadata */
        public C1762k0<Object> currentScopeReads;

        /* renamed from: j, reason: from kotlin metadata */
        public int deriveStateScopeCount;

        /* renamed from: d, reason: from kotlin metadata */
        public int currentToken = -1;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final C59142f<Object, Object> valueToScopes = new C59142f<>();

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final C1768n0<Object, C1762k0<Object>> scopeToValues = new C1768n0<>(0, 1, null);

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final C1770o0<Object> invalidated = new C1770o0<>(0, 1, null);

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final C59138b<InterfaceC3052e<?>> statesToReread = new C59138b<>(new InterfaceC3052e[16], 0);

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53408a0 derivedStateObserver = new C90321a();

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final C59142f<Object, InterfaceC3052e<?>> dependencyToDerivedStates = new C59142f<>();

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final HashMap<InterfaceC3052e<?>, Object> recordedDerivedStateValues = new HashMap<>();

        /* compiled from: SnapshotStateObserver.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"y0/z$a$a", "Ln0/a0;", "Landroidx/compose/runtime/e;", "derivedState", "", "b", "(Landroidx/compose/runtime/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: y0.z$a$a, reason: collision with other inner class name */
        public static final class C90321a implements InterfaceC53408a0 {
            public C90321a() {
            }

            @Override // kotlin.InterfaceC53408a0
            /* renamed from: a */
            public void mo12315a(@NotNull InterfaceC3052e<?> derivedState) {
                a aVar = a.this;
                aVar.deriveStateScopeCount--;
            }

            @Override // kotlin.InterfaceC53408a0
            /* renamed from: b */
            public void mo12316b(@NotNull InterfaceC3052e<?> derivedState) {
                a.this.deriveStateScopeCount++;
            }
        }

        public a(@NotNull Function1<Object, Unit> function1) {
            this.onChanged = function1;
        }

        /* renamed from: c */
        public final void m265948c() {
            this.valueToScopes.m185101b();
            this.scopeToValues.m6167i();
            this.dependencyToDerivedStates.m185101b();
            this.recordedDerivedStateValues.clear();
        }

        /* renamed from: d */
        public final void m265949d(Object scope) {
            int i14 = this.currentToken;
            C1762k0<Object> c1762k0 = this.currentScopeReads;
            if (c1762k0 == null) {
                return;
            }
            long[] jArr = c1762k0.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i15 = 0;
            while (true) {
                long j14 = jArr[i15];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8 - ((~(i15 - length)) >>> 31);
                    for (int i17 = 0; i17 < i16; i17++) {
                        if ((255 & j14) < 128) {
                            int i18 = (i15 << 3) + i17;
                            Object obj = c1762k0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[i18];
                            boolean z14 = c1762k0.values[i18] != i14;
                            if (z14) {
                                m265958m(scope, obj);
                            }
                            if (z14) {
                                c1762k0.m6132q(i18);
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i16 != 8) {
                        return;
                    }
                }
                if (i15 == length) {
                    return;
                } else {
                    i15++;
                }
            }
        }

        /* renamed from: e */
        public final void m265950e(@NotNull Object scope) {
            C1762k0<Object> c1762k0M6174p = this.scopeToValues.m6174p(scope);
            if (c1762k0M6174p == null) {
                return;
            }
            Object[] objArr = c1762k0M6174p.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
            int[] iArr = c1762k0M6174p.values;
            long[] jArr = c1762k0M6174p.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                long j14 = jArr[i14];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8 - ((~(i14 - length)) >>> 31);
                    for (int i16 = 0; i16 < i15; i16++) {
                        if ((255 & j14) < 128) {
                            int i17 = (i14 << 3) + i16;
                            Object obj = objArr[i17];
                            int i18 = iArr[i17];
                            m265958m(scope, obj);
                        }
                        j14 >>= 8;
                    }
                    if (i15 != 8) {
                        return;
                    }
                }
                if (i14 == length) {
                    return;
                } else {
                    i14++;
                }
            }
        }

        @NotNull
        /* renamed from: f */
        public final Function1<Object, Unit> m265951f() {
            return this.onChanged;
        }

        /* renamed from: g */
        public final boolean m265952g() {
            return this.scopeToValues.m6272g();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m265953h() {
            /*
                r15 = this;
                androidx.collection.o0<java.lang.Object> r0 = r15.invalidated
                kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r15 = r15.onChanged
                java.lang.Object[] r1 = r0.elements
                long[] r2 = r0.metadata
                int r3 = r2.length
                int r3 = r3 + (-2)
                if (r3 < 0) goto L47
                r4 = 0
                r5 = r4
            Lf:
                r6 = r2[r5]
                long r8 = ~r6
                r10 = 7
                long r8 = r8 << r10
                long r8 = r8 & r6
                r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r8 = r8 & r10
                int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r8 == 0) goto L42
                int r8 = r5 - r3
                int r8 = ~r8
                int r8 = r8 >>> 31
                r9 = 8
                int r8 = 8 - r8
                r10 = r4
            L29:
                if (r10 >= r8) goto L40
                r11 = 255(0xff, double:1.26E-321)
                long r11 = r11 & r6
                r13 = 128(0x80, double:6.32E-322)
                int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r11 >= 0) goto L3c
                int r11 = r5 << 3
                int r11 = r11 + r10
                r11 = r1[r11]
                r15.invoke(r11)
            L3c:
                long r6 = r6 >> r9
                int r10 = r10 + 1
                goto L29
            L40:
                if (r8 != r9) goto L47
            L42:
                if (r5 == r3) goto L47
                int r5 = r5 + 1
                goto Lf
            L47:
                r0.m6190m()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p760y0.C84471z.a.m265953h():void");
        }

        /* renamed from: i */
        public final void m265954i(@NotNull Object scope, @NotNull Function1<Object, Unit> readObserver, @NotNull Function0<Unit> block) {
            Object obj = this.currentScope;
            C1762k0<Object> c1762k0 = this.currentScopeReads;
            int i14 = this.currentToken;
            this.currentScope = scope;
            this.currentScopeReads = this.scopeToValues.m6268c(scope);
            if (this.currentToken == -1) {
                this.currentToken = C84461p.m265820H().getId();
            }
            InterfaceC53408a0 interfaceC53408a0 = this.derivedStateObserver;
            C59138b<InterfaceC53408a0> c59138bM167616c = C53493s2.m167616c();
            try {
                c59138bM167616c.m185067c(interfaceC53408a0);
                AbstractC84454k.INSTANCE.m265772h(readObserver, null, block);
                c59138bM167616c.m185087y(c59138bM167616c.getSize() - 1);
                Object obj2 = this.currentScope;
                Intrinsics.m123812g(obj2);
                m265949d(obj2);
                this.currentScope = obj;
                this.currentScopeReads = c1762k0;
                this.currentToken = i14;
            } catch (Throwable th4) {
                c59138bM167616c.m185087y(c59138bM167616c.getSize() - 1);
                throw th4;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x0244  */
        /* JADX WARN: Removed duplicated region for block: B:104:0x025a  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x029e A[PHI: r11
  0x029e: PHI (r11v50 boolean) = (r11v49 boolean), (r11v51 boolean) binds: [B:110:0x0275, B:118:0x029c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:178:0x040c A[PHI: r13
  0x040c: PHI (r13v4 boolean) = (r13v3 boolean), (r13v5 boolean) binds: [B:169:0x03de, B:177:0x040a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:216:0x04cb A[PHI: r11
  0x04cb: PHI (r11v14 boolean) = (r11v13 boolean), (r11v15 boolean) binds: [B:207:0x04a2, B:215:0x04c9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:220:0x04dc  */
        /* JADX WARN: Removed duplicated region for block: B:223:0x04ea  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0154 A[PHI: r41
  0x0154: PHI (r41v1 boolean) = (r41v0 boolean), (r41v2 boolean) binds: [B:47:0x0128, B:56:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0233 A[PHI: r11
  0x0233: PHI (r11v59 boolean) = (r11v58 boolean), (r11v60 boolean) binds: [B:88:0x020a, B:96:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean m265955j(@org.jetbrains.annotations.NotNull java.util.Set<? extends java.lang.Object> r45) {
            /*
                Method dump skipped, instructions count: 1388
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p760y0.C84471z.a.m265955j(java.util.Set):boolean");
        }

        /* renamed from: k */
        public final void m265956k(@NotNull Object value) {
            Object obj = this.currentScope;
            Intrinsics.m123812g(obj);
            int i14 = this.currentToken;
            C1762k0<Object> c1762k0 = this.currentScopeReads;
            if (c1762k0 == null) {
                c1762k0 = new C1762k0<>(0, 1, null);
                this.currentScopeReads = c1762k0;
                this.scopeToValues.m6177s(obj, c1762k0);
                Unit unit = Unit.f159932a;
            }
            m265957l(value, i14, obj, c1762k0);
        }

        /* renamed from: l */
        public final void m265957l(Object value, int currentToken, Object currentScope, C1762k0<Object> recordedValues) {
            int i14;
            int i15;
            int i16;
            if (this.deriveStateScopeCount > 0) {
                return;
            }
            int iM6131p = recordedValues.m6131p(value, currentToken, -1);
            int i17 = 2;
            if (!(value instanceof InterfaceC3052e) || iM6131p == currentToken) {
                i14 = 2;
                i15 = -1;
            } else {
                InterfaceC3052e.a aVarMo12502z = ((InterfaceC3052e) value).mo12502z();
                this.recordedDerivedStateValues.put(value, aVarMo12502z.mo12504a());
                AbstractC1774q0<InterfaceC84447g0> abstractC1774q0Mo12505b = aVarMo12502z.mo12505b();
                C59142f<Object, InterfaceC3052e<?>> c59142f = this.dependencyToDerivedStates;
                c59142f.m185106g(value);
                Object[] objArr = abstractC1774q0Mo12505b.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
                long[] jArr = abstractC1774q0Mo12505b.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i18 = 0;
                    while (true) {
                        long j14 = jArr[i18];
                        if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i19 = 8 - ((~(i18 - length)) >>> 31);
                            int i24 = 0;
                            while (i24 < i19) {
                                if ((j14 & 255) < 128) {
                                    i16 = i17;
                                    InterfaceC84447g0 interfaceC84447g0 = (InterfaceC84447g0) objArr[(i18 << 3) + i24];
                                    if (interfaceC84447g0 instanceof AbstractC84449h0) {
                                        ((AbstractC84449h0) interfaceC84447g0).m280463recordReadInh_f27i8$runtime_release(C84446g.m265738a(i16));
                                    }
                                    c59142f.m185100a(interfaceC84447g0, value);
                                } else {
                                    i16 = i17;
                                }
                                j14 >>= 8;
                                i24++;
                                i17 = i16;
                            }
                            i14 = i17;
                            if (i19 != 8) {
                                break;
                            }
                        } else {
                            i14 = i17;
                        }
                        if (i18 == length) {
                            break;
                        }
                        i18++;
                        i17 = i14;
                    }
                } else {
                    i14 = 2;
                }
                i15 = -1;
            }
            if (iM6131p == i15) {
                if (value instanceof AbstractC84449h0) {
                    ((AbstractC84449h0) value).m280463recordReadInh_f27i8$runtime_release(C84446g.m265738a(i14));
                }
                this.valueToScopes.m185100a(value, currentScope);
            }
        }

        /* renamed from: m */
        public final void m265958m(Object scope, Object value) {
            this.valueToScopes.m185105f(value, scope);
            if (!(value instanceof InterfaceC3052e) || this.valueToScopes.m185102c(value)) {
                return;
            }
            this.dependencyToDerivedStates.m185106g(value);
            this.recordedDerivedStateValues.remove(value);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /* renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m265959n(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r34) {
            /*
                Method dump skipped, instructions count: 225
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p760y0.C84471z.a.m265959n(kotlin.jvm.functions.Function1):void");
        }

        /* renamed from: o */
        public final void m265960o(@NotNull InterfaceC3052e<?> derivedState) {
            long[] jArr;
            long[] jArr2;
            int i14;
            C1762k0<Object> c1762k0;
            C1768n0<Object, C1762k0<Object>> c1768n0 = this.scopeToValues;
            int id4 = C84461p.m265820H().getId();
            Object objM6268c = this.valueToScopes.m185103d().m6268c(derivedState);
            if (objM6268c == null) {
                return;
            }
            if (!(objM6268c instanceof C1770o0)) {
                C1762k0<Object> c1762k0M6268c = c1768n0.m6268c(objM6268c);
                if (c1762k0M6268c == null) {
                    c1762k0M6268c = new C1762k0<>(0, 1, null);
                    c1768n0.m6177s(objM6268c, c1762k0M6268c);
                    Unit unit = Unit.f159932a;
                }
                m265957l(derivedState, id4, objM6268c, c1762k0M6268c);
                return;
            }
            C1770o0 c1770o0 = (C1770o0) objM6268c;
            Object[] objArr = c1770o0.elements;
            long[] jArr3 = c1770o0.metadata;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i15 = 0;
            while (true) {
                long j14 = jArr3[i15];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8;
                    int i17 = 8 - ((~(i15 - length)) >>> 31);
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j14 & 255) < 128) {
                            i14 = i16;
                            Object obj = objArr[(i15 << 3) + i18];
                            C1762k0<Object> c1762k0M6268c2 = c1768n0.m6268c(obj);
                            jArr2 = jArr3;
                            if (c1762k0M6268c2 == null) {
                                c1762k0 = new C1762k0<>(0, 1, null);
                                c1768n0.m6177s(obj, c1762k0);
                                Unit unit2 = Unit.f159932a;
                            } else {
                                c1762k0 = c1762k0M6268c2;
                            }
                            m265957l(derivedState, id4, obj, c1762k0);
                        } else {
                            jArr2 = jArr3;
                            i14 = i16;
                        }
                        j14 >>= i14;
                        i18++;
                        i16 = i14;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i17 != i16) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i15 == length) {
                    return;
                }
                i15++;
                jArr3 = jArr;
            }
        }
    }

    /* compiled from: SnapshotStateObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "", "applied", "Ly0/k;", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Set;Ly0/k;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: y0.z$b */
    public static final class b extends Lambda implements Function2<Set<? extends Object>, AbstractC84454k, Unit> {
        public b() {
            super(2);
        }

        /* renamed from: a */
        public final void m265961a(@NotNull Set<? extends Object> set, @NotNull AbstractC84454k abstractC84454k) {
            C84471z.this.m265934i(set);
            if (C84471z.this.m265938m()) {
                C84471z.this.m265943r();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends Object> set, AbstractC84454k abstractC84454k) {
            m265961a(set, abstractC84454k);
            return Unit.f159932a;
        }
    }

    /* compiled from: SnapshotStateObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: y0.z$c */
    public static final class c extends Lambda implements Function1<Object, Unit> {
        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m265962a(@NotNull Object obj) {
            if (C84471z.this.isPaused) {
                return;
            }
            C59138b c59138b = C84471z.this.observedScopeMaps;
            C84471z c84471z = C84471z.this;
            synchronized (c59138b) {
                a aVar = c84471z.currentMap;
                Intrinsics.m123812g(aVar);
                aVar.m265956k(obj);
                Unit unit = Unit.f159932a;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m265962a(obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: SnapshotStateObserver.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y0.z$d */
    public static final class d extends Lambda implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            do {
                C59138b c59138b = C84471z.this.observedScopeMaps;
                C84471z c84471z = C84471z.this;
                synchronized (c59138b) {
                    try {
                        if (!c84471z.sendingNotifications) {
                            c84471z.sendingNotifications = true;
                            try {
                                C59138b c59138b2 = c84471z.observedScopeMaps;
                                int size = c59138b2.getSize();
                                if (size > 0) {
                                    Object[] objArrM185078p = c59138b2.m185078p();
                                    int i14 = 0;
                                    do {
                                        ((a) objArrM185078p[i14]).m265953h();
                                        i14++;
                                    } while (i14 < size);
                                }
                                c84471z.sendingNotifications = false;
                            } finally {
                            }
                        }
                        Unit unit = Unit.f159932a;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } while (C84471z.this.m265938m());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C84471z(@NotNull Function1<? super Function0<Unit>, Unit> function1) {
        this.onChangedExecutor = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m265934i(Set<? extends Object> set) {
        Object obj;
        List listV0;
        do {
            obj = this.pendingChanges.get();
            if (obj == null) {
                listV0 = set;
            } else if (obj instanceof Set) {
                listV0 = C41063f.m123530q(obj, set);
            } else {
                if (!(obj instanceof List)) {
                    m265942q();
                    throw new KotlinNothingValueException();
                }
                listV0 = CollectionsKt.m123319V0((Collection) obj, C41062e.m123518e(set));
            }
        } while (!C76896e1.m240924a(this.pendingChanges, obj, listV0));
    }

    /* renamed from: j */
    public final void m265935j() {
        synchronized (this.observedScopeMaps) {
            try {
                C59138b<a> c59138b = this.observedScopeMaps;
                int size = c59138b.getSize();
                if (size > 0) {
                    a[] aVarArrM185078p = c59138b.m185078p();
                    int i14 = 0;
                    do {
                        aVarArrM185078p[i14].m265948c();
                        i14++;
                    } while (i14 < size);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: k */
    public final void m265936k(@NotNull Object scope) {
        synchronized (this.observedScopeMaps) {
            try {
                C59138b<a> c59138b = this.observedScopeMaps;
                int size = c59138b.getSize();
                int i14 = 0;
                for (int i15 = 0; i15 < size; i15++) {
                    a aVar = c59138b.m185078p()[i15];
                    aVar.m265950e(scope);
                    if (!aVar.m265952g()) {
                        i14++;
                    } else if (i14 > 0) {
                        c59138b.m185078p()[i15 - i14] = c59138b.m185078p()[i15];
                    }
                }
                int i16 = size - i14;
                ArraysKt___ArraysJvmKt.m123164v(c59138b.m185078p(), null, i16, size);
                c59138b.m185064C(i16);
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: l */
    public final void m265937l(@NotNull Function1<Object, Boolean> predicate) {
        synchronized (this.observedScopeMaps) {
            try {
                C59138b<a> c59138b = this.observedScopeMaps;
                int size = c59138b.getSize();
                int i14 = 0;
                for (int i15 = 0; i15 < size; i15++) {
                    a aVar = c59138b.m185078p()[i15];
                    aVar.m265959n(predicate);
                    if (!aVar.m265952g()) {
                        i14++;
                    } else if (i14 > 0) {
                        c59138b.m185078p()[i15 - i14] = c59138b.m185078p()[i15];
                    }
                }
                int i16 = size - i14;
                ArraysKt___ArraysJvmKt.m123164v(c59138b.m185078p(), null, i16, size);
                c59138b.m185064C(i16);
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: m */
    public final boolean m265938m() {
        boolean z14;
        synchronized (this.observedScopeMaps) {
            z14 = this.sendingNotifications;
        }
        if (z14) {
            return false;
        }
        boolean z15 = false;
        while (true) {
            Set<? extends Object> setM265941p = m265941p();
            if (setM265941p == null) {
                return z15;
            }
            synchronized (this.observedScopeMaps) {
                try {
                    C59138b<a> c59138b = this.observedScopeMaps;
                    int size = c59138b.getSize();
                    if (size > 0) {
                        a[] aVarArrM185078p = c59138b.m185078p();
                        int i14 = 0;
                        do {
                            z15 = aVarArrM185078p[i14].m265955j(setM265941p) || z15;
                            i14++;
                        } while (i14 < size);
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: n */
    public final <T> a m265939n(Function1<? super T, Unit> onChanged) {
        a aVar;
        C59138b<a> c59138b = this.observedScopeMaps;
        int size = c59138b.getSize();
        if (size > 0) {
            a[] aVarArrM185078p = c59138b.m185078p();
            int i14 = 0;
            do {
                aVar = aVarArrM185078p[i14];
                if (aVar.m265951f() == onChanged) {
                    break;
                }
                i14++;
            } while (i14 < size);
            aVar = null;
        } else {
            aVar = null;
        }
        a aVar2 = aVar;
        if (aVar2 != null) {
            return aVar2;
        }
        Intrinsics.m123813h(onChanged, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        a aVar3 = new a((Function1) TypeIntrinsics.m123877f(onChanged, 1));
        this.observedScopeMaps.m185067c(aVar3);
        return aVar3;
    }

    /* renamed from: o */
    public final <T> void m265940o(@NotNull T scope, @NotNull Function1<? super T, Unit> onValueChangedForScope, @NotNull Function0<Unit> block) {
        a aVarM265939n;
        synchronized (this.observedScopeMaps) {
            aVarM265939n = m265939n(onValueChangedForScope);
        }
        boolean z14 = this.isPaused;
        a aVar = this.currentMap;
        long j14 = this.currentMapThreadId;
        if (j14 != -1) {
            if (!(j14 == C53412b.m167368a())) {
                C53476o1.m167579a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j14 + "), currentThread={id=" + C53412b.m167368a() + ", name=" + C53412b.m167369b() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            }
        }
        try {
            this.isPaused = false;
            this.currentMap = aVarM265939n;
            this.currentMapThreadId = C53412b.m167368a();
            aVarM265939n.m265954i(scope, this.readObserver, block);
        } finally {
            this.currentMap = aVar;
            this.isPaused = z14;
            this.currentMapThreadId = j14;
        }
    }

    /* renamed from: p */
    public final Set<Object> m265941p() {
        Object obj;
        Object objSubList;
        Set<Object> set;
        do {
            obj = this.pendingChanges.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof Set) {
                set = (Set) obj;
            } else {
                if (!(obj instanceof List)) {
                    m265942q();
                    throw new KotlinNothingValueException();
                }
                List list = (List) obj;
                Set<Object> set2 = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            }
        } while (!C76896e1.m240924a(this.pendingChanges, obj, objSubList));
        return set;
    }

    /* renamed from: q */
    public final Void m265942q() {
        C3049b.m12492t("Unexpected notification");
        throw new KotlinNothingValueException();
    }

    /* renamed from: r */
    public final void m265943r() {
        this.onChangedExecutor.invoke(new d());
    }

    /* renamed from: s */
    public final void m265944s() {
        this.applyUnsubscribe = AbstractC84454k.INSTANCE.m265773i(this.applyObserver);
    }

    /* renamed from: t */
    public final void m265945t() {
        InterfaceC84444f interfaceC84444f = this.applyUnsubscribe;
        if (interfaceC84444f != null) {
            interfaceC84444f.dispose();
        }
    }
}
