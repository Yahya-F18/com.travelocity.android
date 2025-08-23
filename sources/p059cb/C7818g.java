package p059cb;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.apollographql.apollo.exception.DefaultApolloException;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import na.C53885g;
import na.C53889k;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import p059cb.C7819h;

/* compiled from: multipart.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\"\u0018\u0010\r\u001a\u00020\n*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u000f\u001a\u00020\n*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lna/k;", ReqResponseLog.KEY_RESPONSE, "Law3/i;", "Lokio/BufferedSource;", "e", "(Lna/k;)Law3/i;", "", "contentType", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", "d", "(Lna/k;)Z", "isMultipart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isGraphQLResponse", "apollo-runtime_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cb.g */
/* loaded from: classes12.dex */
public final class C7818g {

    /* compiled from: multipart.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lokio/BufferedSource;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.internal.MultipartKt$multipartBodyFlow$1", m123675f = "multipart.kt", m123676l = {29}, m123677m = "invokeSuspend")
    /* renamed from: cb.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super BufferedSource>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40136d;

        /* renamed from: e */
        public /* synthetic */ Object f40137e;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<C7819h> f40138f;

        /* renamed from: g */
        public final /* synthetic */ C53889k f40139g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<C7819h> objectRef, C53889k c53889k, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40138f = objectRef;
            this.f40139g = c53889k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f40138f, this.f40139g, continuation);
            aVar.f40137e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super BufferedSource> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [T, cb.h] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            InterfaceC5606j interfaceC5606j;
            BufferedSource body;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f40136d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j2 = (InterfaceC5606j) this.f40137e;
                Ref.ObjectRef<C7819h> objectRef = this.f40138f;
                BufferedSource bufferedSourceM168855a = this.f40139g.m168855a();
                Intrinsics.m123812g(bufferedSourceM168855a);
                String strM32243b = C7818g.m32243b(C53885g.m168841a(this.f40139g.m168856b(), HttpConstants.Headers.CONTENT_TYPE));
                if (strM32243b == null) {
                    throw new DefaultApolloException("Expected the Content-Type to have a boundary parameter", null, 2, null);
                }
                objectRef.f160328d = new C7819h(bufferedSourceM168855a, strM32243b);
                interfaceC5606j = interfaceC5606j2;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5606j = (InterfaceC5606j) this.f40137e;
                ResultKt.m122984b(obj);
            }
            do {
                C7819h c7819h = this.f40138f.f160328d;
                Intrinsics.m123812g(c7819h);
                C7819h.b bVarM32252f = c7819h.m32252f();
                if (bVarM32252f == null) {
                    return Unit.f159932a;
                }
                body = bVarM32252f.getBody();
                this.f40137e = interfaceC5606j;
                this.f40136d = 1;
            } while (interfaceC5606j.emit(body, this) != objM68194g);
            return objM68194g;
        }
    }

    /* compiled from: multipart.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lokio/BufferedSource;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.internal.MultipartKt$multipartBodyFlow$2", m123675f = "multipart.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cb.g$b */
    public static final class b extends SuspendLambda implements Function3<InterfaceC5606j<? super BufferedSource>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40140d;

        /* renamed from: e */
        public /* synthetic */ Object f40141e;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<C7819h> f40142f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.ObjectRef<C7819h> objectRef, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f40142f = objectRef;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super BufferedSource> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f40142f, continuation);
            bVar.f40141e = interfaceC5606j;
            return bVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Unit unit;
            C23268a.m68194g();
            if (this.f40140d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Ref.ObjectRef<C7819h> objectRef = this.f40142f;
            try {
                Result.Companion companion = Result.INSTANCE;
                C7819h c7819h = objectRef.f160328d;
                if (c7819h != null) {
                    c7819h.close();
                    unit = Unit.f159932a;
                } else {
                    unit = null;
                }
                Result.m122974b(unit);
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m122974b(ResultKt.m122983a(th4));
            }
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final String m32243b(String str) {
        Object next;
        List listS0;
        String str2;
        if (str == null) {
            return null;
        }
        List listS02 = StringsKt.m130298S0(str, new char[]{';'}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listS02, 10));
        Iterator it = listS02.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.m130352t1((String) it.next()).toString());
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (C41405k.m130413P((String) next, "boundary=", false, 2, null)) {
                break;
            }
        }
        String str3 = (String) next;
        if (str3 == null || (listS0 = StringsKt.m130298S0(str3, new char[]{'='}, false, 0, 6, null)) == null || (str2 = (String) CollectionsKt.m123365x0(listS0, 1)) == null) {
            return null;
        }
        return StringsKt.m130354u1(str2, '\"', '\'');
    }

    /* renamed from: c */
    public static final boolean m32244c(@NotNull C53889k c53889k) {
        Intrinsics.checkNotNullParameter(c53889k, "<this>");
        String strM168841a = C53885g.m168841a(c53889k.m168856b(), HttpConstants.Headers.CONTENT_TYPE);
        return strM168841a != null && C41405k.m130411N(strM168841a, "application/graphql-response+json", true);
    }

    /* renamed from: d */
    public static final boolean m32245d(@NotNull C53889k c53889k) {
        Intrinsics.checkNotNullParameter(c53889k, "<this>");
        String strM168841a = C53885g.m168841a(c53889k.m168856b(), HttpConstants.Headers.CONTENT_TYPE);
        return strM168841a != null && C41405k.m130411N(strM168841a, "multipart/", true);
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC5604i<BufferedSource> m32246e(@NotNull C53889k response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        return C5608k.m25668S(C5608k.m25659J(new a(objectRef, response, null)), new b(objectRef, null));
    }
}
