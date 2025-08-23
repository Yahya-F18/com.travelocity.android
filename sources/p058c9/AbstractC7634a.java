package p058c9;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p058c9.InterfaceC7640g;
import p173d9.InterfaceC21376d;

/* compiled from: Transacter.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u001e\u0010\u0014\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00130\u0011H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lc9/a;", "", "Ld9/d;", "driver", "<init>", "(Ld9/d;)V", "R", "Lc9/g$b;", "transaction", "enclosing", "", "thrownException", "returnValue", PhoneLaunchActivity.TAG, "(Lc9/g$b;Lc9/g$b;Ljava/lang/Throwable;Ljava/lang/Object;)Ljava/lang/Object;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lkotlin/Function1;", "", "", "tableProvider", "e", "(ILkotlin/jvm/functions/Function1;)V", "count", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Ljava/lang/String;", "b", "Ld9/d;", "d", "()Ld9/d;", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c9.a */
/* loaded from: classes12.dex */
public abstract class AbstractC7634a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21376d driver;

    /* compiled from: Transacter.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: c9.a$a */
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC7640g.b f39278d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC7640g.b bVar) {
            super(1);
            this.f39278d = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f39278d.m31742g().add(it);
        }
    }

    /* compiled from: Transacter.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: c9.a$b */
    public static final class b extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Set<String> f39279d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Set<String> set) {
            super(1);
            this.f39279d = set;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f39279d.add(it);
        }
    }

    public AbstractC7634a(@NotNull InterfaceC21376d driver) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        this.driver = driver;
    }

    @NotNull
    /* renamed from: c */
    public final String m31723c(int count) {
        if (count == 0) {
            return "()";
        }
        StringBuilder sb4 = new StringBuilder(count + 2);
        sb4.append("(?");
        int i14 = count - 1;
        for (int i15 = 0; i15 < i14; i15++) {
            sb4.append(",?");
        }
        sb4.append(')');
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final InterfaceC21376d getDriver() {
        return this.driver;
    }

    /* renamed from: e */
    public final void m31725e(int identifier, @NotNull Function1<? super Function1<? super String, Unit>, Unit> tableProvider) {
        Intrinsics.checkNotNullParameter(tableProvider, "tableProvider");
        InterfaceC7640g.b bVarMo62748E = this.driver.mo62748E();
        if (bVarMo62748E != null) {
            if (bVarMo62748E.m31745j().add(Integer.valueOf(identifier))) {
                tableProvider.invoke(new a(bVarMo62748E));
            }
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            tableProvider.invoke(new b(linkedHashSet));
            InterfaceC21376d interfaceC21376d = this.driver;
            String[] strArr = (String[]) linkedHashSet.toArray(new String[0]);
            interfaceC21376d.mo62750G0((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    /* renamed from: f */
    public final <R> R m31726f(@NotNull InterfaceC7640g.b transaction, InterfaceC7640g.b enclosing, Throwable thrownException, R returnValue) throws Throwable {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        boolean z14 = false;
        if (enclosing != null) {
            if (transaction.getSuccessful() && transaction.getChildrenSuccessful()) {
                z14 = true;
            }
            enclosing.m31747l(z14);
            enclosing.m31743h().addAll(transaction.m31743h());
            enclosing.m31744i().addAll(transaction.m31744i());
            enclosing.m31745j().addAll(transaction.m31745j());
            enclosing.m31742g().addAll(transaction.m31742g());
        } else if (transaction.getSuccessful() && transaction.getChildrenSuccessful()) {
            if (!transaction.m31742g().isEmpty()) {
                InterfaceC21376d interfaceC21376d = this.driver;
                String[] strArr = (String[]) transaction.m31742g().toArray(new String[0]);
                interfaceC21376d.mo62750G0((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            transaction.m31742g().clear();
            transaction.m31745j().clear();
            Iterator<T> it = transaction.m31743h().iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            transaction.m31743h().clear();
        } else {
            try {
                Iterator<T> it4 = transaction.m31744i().iterator();
                while (it4.hasNext()) {
                    ((Function0) it4.next()).invoke();
                }
                transaction.m31744i().clear();
            } catch (Throwable th4) {
                if (thrownException == null) {
                    throw th4;
                }
                throw new Throwable("Exception while rolling back from an exception.\nOriginal exception: " + thrownException + "\nwith cause " + thrownException.getCause() + "\n\nRollback exception: " + th4, th4);
            }
        }
        if (enclosing == null && (thrownException instanceof C7638e)) {
            return (R) ((C7638e) thrownException).getValue();
        }
        if (thrownException == null) {
            return returnValue;
        }
        throw thrownException;
    }
}
