package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveFunction;
import kotlin.DeepRecursiveKt;
import kotlin.DeepRecursiveScope;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70110g0;
import sw3.AbstractC70113i;
import sw3.C70098a0;
import sw3.C70101c;
import sw3.C70104d0;
import sw3.C70128w;
import sw3.JsonConfiguration;

/* compiled from: JsonTreeReader.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ \u0010\u000e\u001a\u00020\b*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Ltw3/h0;", "", "Lsw3/g;", "configuration", "Ltw3/a;", "lexer", "<init>", "(Lsw3/g;Ltw3/a;)V", "Lsw3/i;", "e", "()Lsw3/i;", "i", "Lkotlin/DeepRecursiveScope;", "", "h", "(Lkotlin/DeepRecursiveScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PhoneLaunchActivity.TAG, "", "isString", "Lsw3/g0;", "j", "(Z)Lsw3/g0;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltw3/a;", "b", "Z", "isLenient", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trailingCommaAllowed", "", "d", "I", "stackDepth", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.h0 */
/* loaded from: classes11.dex */
public final class C74334h0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final JsonReader lexer;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isLenient;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean trailingCommaAllowed;

    /* renamed from: d, reason: from kotlin metadata */
    public int stackDepth;

    /* compiled from: JsonTreeReader.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lkotlin/DeepRecursiveScope;", "", "Lsw3/i;", "it", "<anonymous>", "(Lkotlin/DeepRecursiveScope;V)Lkotlinx/serialization/json/JsonElement;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", m123675f = "JsonTreeReader.kt", m123676l = {115}, m123677m = "invokeSuspend")
    /* renamed from: tw3.h0$a */
    public static final class a extends RestrictedSuspendLambda implements Function3<DeepRecursiveScope<Unit, AbstractC70113i>, Unit, Continuation<? super AbstractC70113i>, Object> {

        /* renamed from: d */
        public int f300303d;

        /* renamed from: e */
        public /* synthetic */ Object f300304e;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f300303d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                DeepRecursiveScope deepRecursiveScope = (DeepRecursiveScope) this.f300304e;
                byte bMo234120F = C74334h0.this.lexer.mo234120F();
                if (bMo234120F == 1) {
                    return C74334h0.this.m234222j(true);
                }
                if (bMo234120F == 0) {
                    return C74334h0.this.m234222j(false);
                }
                if (bMo234120F != 6) {
                    if (bMo234120F == 8) {
                        return C74334h0.this.m234218f();
                    }
                    JsonReader.m234113x(C74334h0.this.lexer, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                C74334h0 c74334h0 = C74334h0.this;
                this.f300303d = 1;
                obj = c74334h0.m234220h(deepRecursiveScope, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return (AbstractC70113i) obj;
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(DeepRecursiveScope<Unit, AbstractC70113i> deepRecursiveScope, Unit unit, Continuation<? super AbstractC70113i> continuation) {
            a aVar = C74334h0.this.new a(continuation);
            aVar.f300304e = deepRecursiveScope;
            return aVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: JsonTreeReader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.serialization.json.internal.JsonTreeReader", m123675f = "JsonTreeReader.kt", m123676l = {24}, m123677m = "readObject")
    /* renamed from: tw3.h0$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f300306d;

        /* renamed from: e */
        public Object f300307e;

        /* renamed from: f */
        public Object f300308f;

        /* renamed from: g */
        public Object f300309g;

        /* renamed from: h */
        public /* synthetic */ Object f300310h;

        /* renamed from: j */
        public int f300312j;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f300310h = obj;
            this.f300312j |= Integer.MIN_VALUE;
            return C74334h0.this.m234220h(null, this);
        }
    }

    public C74334h0(@NotNull JsonConfiguration configuration, @NotNull JsonReader lexer) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.lexer = lexer;
        this.isLenient = configuration.getIsLenient();
        this.trailingCommaAllowed = configuration.getAllowTrailingComma();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC70113i m234217e() {
        byte bMo234120F = this.lexer.mo234120F();
        if (bMo234120F == 1) {
            return m234222j(true);
        }
        if (bMo234120F == 0) {
            return m234222j(false);
        }
        if (bMo234120F == 6) {
            int i14 = this.stackDepth + 1;
            this.stackDepth = i14;
            this.stackDepth--;
            return i14 == 200 ? m234219g() : m234221i();
        }
        if (bMo234120F == 8) {
            return m234218f();
        }
        JsonReader.m234113x(this.lexer, "Cannot read Json element because of unexpected " + C74321b.m234163c(bMo234120F), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: f */
    public final AbstractC70113i m234218f() {
        byte bMo234140j = this.lexer.mo234140j();
        if (this.lexer.mo234120F() == 4) {
            JsonReader.m234113x(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.lexer.mo234135e()) {
            arrayList.add(m234217e());
            bMo234140j = this.lexer.mo234140j();
            if (bMo234140j != 4) {
                JsonReader jsonReader = this.lexer;
                boolean z14 = bMo234140j == 9;
                int i14 = jsonReader.currentPosition;
                if (!z14) {
                    JsonReader.m234113x(jsonReader, "Expected end of the array or comma", i14, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bMo234140j == 8) {
            this.lexer.m234141k((byte) 9);
        } else if (bMo234140j == 4) {
            if (!this.trailingCommaAllowed) {
                C74357t.m234296h(this.lexer, "array");
                throw new KotlinNothingValueException();
            }
            this.lexer.m234141k((byte) 9);
        }
        return new C70101c(arrayList);
    }

    /* renamed from: g */
    public final AbstractC70113i m234219g() {
        return (AbstractC70113i) DeepRecursiveKt.m122951b(new DeepRecursiveFunction(new a(null)), Unit.f159932a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009a -> B:27:0x00a5). Please report as a decompilation issue!!! */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m234220h(kotlin.DeepRecursiveScope<kotlin.Unit, sw3.AbstractC70113i> r19, kotlin.coroutines.Continuation<? super sw3.AbstractC70113i> r20) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tw3.C74334h0.m234220h(kotlin.DeepRecursiveScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public final AbstractC70113i m234221i() {
        byte bM234141k = this.lexer.m234141k((byte) 6);
        if (this.lexer.mo234120F() == 4) {
            JsonReader.m234113x(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (true) {
            if (!this.lexer.mo234135e()) {
                break;
            }
            String strM234146q = this.isLenient ? this.lexer.m234146q() : this.lexer.m234144o();
            this.lexer.m234141k((byte) 5);
            linkedHashMap.put(strM234146q, m234217e());
            bM234141k = this.lexer.mo234140j();
            if (bM234141k != 4) {
                if (bM234141k != 7) {
                    JsonReader.m234113x(this.lexer, "Expected end of the object or comma", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bM234141k == 6) {
            this.lexer.m234141k((byte) 7);
        } else if (bM234141k == 4) {
            if (!this.trailingCommaAllowed) {
                C74357t.m234297i(this.lexer, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this.lexer.m234141k((byte) 7);
        }
        return new C70104d0(linkedHashMap);
    }

    /* renamed from: j */
    public final AbstractC70110g0 m234222j(boolean isString) {
        String strM234146q = (this.isLenient || !isString) ? this.lexer.m234146q() : this.lexer.m234144o();
        return (isString || !Intrinsics.m123810e(strM234146q, "null")) ? new C70128w(strM234146q, isString, null, 4, null) : C70098a0.INSTANCE;
    }
}
