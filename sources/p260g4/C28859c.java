package p260g4;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p199e4.InterfaceC23922c;
import p199e4.InterfaceC23924e;
import p229f4.C26335b;
import p278h4.AbstractC31320d;
import p278h4.C31319c;
import xv3.InterfaceC84103o0;

/* compiled from: PreferenceDataStoreDelegate.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001BI\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n0\t\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u00022\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R,\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lg4/c;", "Lkotlin/properties/ReadOnlyProperty;", "Landroid/content/Context;", "Le4/e;", "Lh4/d;", "", "name", "Lf4/b;", "corruptionHandler", "Lkotlin/Function1;", "", "Le4/c;", "produceMigrations", "Lxv3/o0;", "scope", "<init>", "(Ljava/lang/String;Lf4/b;Lkotlin/jvm/functions/Function1;Lxv3/o0;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "b", "(Landroid/content/Context;Lkotlin/reflect/KProperty;)Le4/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "Lf4/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "d", "Lxv3/o0;", "", "e", "Ljava/lang/Object;", "lock", PhoneLaunchActivity.TAG, "Le4/e;", "INSTANCE", "datastore-preferences_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: g4.c */
/* loaded from: classes.dex */
public final class C28859c implements ReadOnlyProperty<Context, InterfaceC23924e<AbstractC31320d>> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata */
    public final C26335b<AbstractC31320d> corruptionHandler;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<Context, List<InterfaceC23922c<AbstractC31320d>>> produceMigrations;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* renamed from: f, reason: from kotlin metadata */
    public volatile InterfaceC23924e<AbstractC31320d> INSTANCE;

    /* compiled from: PreferenceDataStoreDelegate.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", "Ljava/io/File;"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: g4.c$a */
    public static final class a extends Lambda implements Function0<File> {

        /* renamed from: d */
        public final /* synthetic */ Context f107035d;

        /* renamed from: e */
        public final /* synthetic */ C28859c f107036e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, C28859c c28859c) {
            super(0);
            this.f107035d = context;
            this.f107036e = c28859c;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final File invoke() {
            Context applicationContext = this.f107035d;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return C28858b.m85937a(applicationContext, this.f107036e.name);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C28859c(@NotNull String name, C26335b<AbstractC31320d> c26335b, @NotNull Function1<? super Context, ? extends List<? extends InterfaceC23922c<AbstractC31320d>>> produceMigrations, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.name = name;
        this.corruptionHandler = c26335b;
        this.produceMigrations = produceMigrations;
        this.scope = scope;
        this.lock = new Object();
    }

    @Override // kotlin.properties.ReadOnlyProperty
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC23924e<AbstractC31320d> getValue(@NotNull Context thisRef, @NotNull KProperty<?> property) {
        InterfaceC23924e<AbstractC31320d> interfaceC23924e;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC23924e<AbstractC31320d> interfaceC23924e2 = this.INSTANCE;
        if (interfaceC23924e2 != null) {
            return interfaceC23924e2;
        }
        synchronized (this.lock) {
            try {
                if (this.INSTANCE == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    C31319c c31319c = C31319c.f117302a;
                    C26335b<AbstractC31320d> c26335b = this.corruptionHandler;
                    Function1<Context, List<InterfaceC23922c<AbstractC31320d>>> function1 = this.produceMigrations;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.INSTANCE = c31319c.m93321a(c26335b, function1.invoke(applicationContext), this.scope, new a(applicationContext, this));
                }
                interfaceC23924e = this.INSTANCE;
                Intrinsics.m123812g(interfaceC23924e);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC23924e;
    }
}
