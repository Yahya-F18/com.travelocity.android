package p058c9;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;
import p234f9.C26596a;

/* compiled from: Transacter.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ>\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u001d\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\b\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lc9/g;", "Lc9/h;", "R", "", "noEnclosing", "Lkotlin/Function1;", "Lc9/j;", "Lkotlin/ExtensionFunctionType;", "bodyWithReturn", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "b", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: c9.g */
/* loaded from: classes12.dex */
public interface InterfaceC7640g extends InterfaceC7641h {

    /* compiled from: Transacter.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: c9.g$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m31735a(InterfaceC7640g interfaceC7640g, boolean z14, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transactionWithResult");
            }
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return interfaceC7640g.mo31734a(z14, function1);
        }
    }

    /* compiled from: Transacter.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000e\u0010\u0003R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R&\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00130\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R&\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00130\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010%\u001a\u0004\b!\u0010'\"\u0004\b*\u0010)R$\u00102\u001a\u0004\u0018\u00010,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00103\u001a\u0004\u0018\u00010\u00008$X¤\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0005¨\u00064"}, m122960d2 = {"Lc9/g$b;", "", "<init>", "()V", "b", "()Lc9/g$b;", "", "successful", "Ld9/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Ld9/b;", "d", "()Ld9/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "J", "ownerThreadId", "", "Lkotlin/Function0;", "Ljava/util/List;", "h", "()Ljava/util/List;", "postCommitHooks", "i", "postRollbackHooks", "", "", "Ljava/util/Set;", "j", "()Ljava/util/Set;", "registeredQueries", "", "e", "g", "pendingTables", PhoneLaunchActivity.TAG, "Z", "k", "()Z", "m", "(Z)V", "l", "childrenSuccessful", "Lc9/h;", "Lc9/h;", "getTransacter$runtime", "()Lc9/h;", "n", "(Lc9/h;)V", "transacter", "enclosingTransaction", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: c9.g$b */
    public static abstract class b {

        /* renamed from: f, reason: from kotlin metadata */
        public boolean successful;

        /* renamed from: h, reason: from kotlin metadata */
        public InterfaceC7641h transacter;

        /* renamed from: a, reason: from kotlin metadata */
        public final long ownerThreadId = C26596a.m78923a();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<Function0<Unit>> postCommitHooks = new ArrayList();

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<Function0<Unit>> postRollbackHooks = new ArrayList();

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Set<Integer> registeredQueries = new LinkedHashSet();

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final Set<String> pendingTables = new LinkedHashSet();

        /* renamed from: g, reason: from kotlin metadata */
        public boolean childrenSuccessful = true;

        /* renamed from: a */
        public final void m31736a() {
            if (this.ownerThreadId != C26596a.m78923a()) {
                throw new IllegalStateException("Transaction objects (`TransactionWithReturn` and `TransactionWithoutReturn`) must be used\nonly within the transaction lambda scope.");
            }
        }

        /* renamed from: b */
        public final b m31737b() {
            return mo31741f();
        }

        @NotNull
        /* renamed from: c */
        public abstract InterfaceC21374b<Unit> mo31738c(boolean successful);

        @NotNull
        /* renamed from: d */
        public final InterfaceC21374b<Unit> m31739d() {
            m31736a();
            return mo31738c(this.successful && this.childrenSuccessful);
        }

        /* renamed from: e, reason: from getter */
        public final boolean getChildrenSuccessful() {
            return this.childrenSuccessful;
        }

        /* renamed from: f */
        public abstract b mo31741f();

        @NotNull
        /* renamed from: g */
        public final Set<String> m31742g() {
            return this.pendingTables;
        }

        @NotNull
        /* renamed from: h */
        public final List<Function0<Unit>> m31743h() {
            return this.postCommitHooks;
        }

        @NotNull
        /* renamed from: i */
        public final List<Function0<Unit>> m31744i() {
            return this.postRollbackHooks;
        }

        @NotNull
        /* renamed from: j */
        public final Set<Integer> m31745j() {
            return this.registeredQueries;
        }

        /* renamed from: k, reason: from getter */
        public final boolean getSuccessful() {
            return this.successful;
        }

        /* renamed from: l */
        public final void m31747l(boolean z14) {
            this.childrenSuccessful = z14;
        }

        /* renamed from: m */
        public final void m31748m(boolean z14) {
            this.successful = z14;
        }

        /* renamed from: n */
        public final void m31749n(InterfaceC7641h interfaceC7641h) {
            this.transacter = interfaceC7641h;
        }
    }

    /* renamed from: a */
    <R> R mo31734a(boolean noEnclosing, @NotNull Function1<? super InterfaceC7643j<R>, ? extends R> bodyWithReturn);
}
