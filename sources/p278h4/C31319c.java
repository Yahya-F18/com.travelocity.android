package p278h4;

import com.activeandroid.DatabaseHelper;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gu3.C30752e;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p199e4.C23925f;
import p199e4.InterfaceC23922c;
import p199e4.InterfaceC23924e;
import p229f4.C26335b;
import xv3.InterfaceC84103o0;

/* compiled from: PreferenceDataStoreFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lh4/c;", "", "<init>", "()V", "Lf4/b;", "Lh4/d;", "corruptionHandler", "", "Le4/c;", DatabaseHelper.MIGRATION_PATH, "Lxv3/o0;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Le4/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf4/b;Ljava/util/List;Lxv3/o0;Lkotlin/jvm/functions/Function0;)Le4/e;", "datastore-preferences-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: h4.c */
/* loaded from: classes.dex */
public final class C31319c {

    /* renamed from: a */
    @NotNull
    public static final C31319c f117302a = new C31319c();

    /* compiled from: PreferenceDataStoreFactory.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", "Ljava/io/File;"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: h4.c$a */
    public static final class a extends Lambda implements Function0<File> {

        /* renamed from: d */
        public final /* synthetic */ Function0<File> f117303d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<? extends File> function0) {
            super(0);
            this.f117303d = function0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final File invoke() {
            File fileInvoke = this.f117303d.invoke();
            String strM91804p = C30752e.m91804p(fileInvoke);
            C31324h c31324h = C31324h.f117310a;
            if (Intrinsics.m123810e(strM91804p, c31324h.m93340f())) {
                return fileInvoke;
            }
            throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: " + c31324h.m93340f()).toString());
        }
    }

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public final InterfaceC23924e<AbstractC31320d> m93321a(C26335b<AbstractC31320d> corruptionHandler, @NotNull List<? extends InterfaceC23922c<AbstractC31320d>> migrations, @NotNull InterfaceC84103o0 scope, @NotNull Function0<? extends File> produceFile) {
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        return new C31318b(C23925f.f83955a.m70361a(C31324h.f117310a, corruptionHandler, migrations, scope, new a(produceFile)));
    }
}
