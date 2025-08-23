package kotlin.reflect.jvm.internal.calls;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnnotationConstructorCaller.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002)*BA\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u0017\u0010\u001eR\u001e\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0018R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0018R\u0016\u0010%\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010$R\u0014\u0010(\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006+"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "Ljava/lang/Class;", "jClass", "", "", "parameterNames", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "callMode", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "origin", "Ljava/lang/reflect/Method;", "methods", "<init>", "(Ljava/lang/Class;Ljava/util/List;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;)V", "", "args", "", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Class;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "d", "Ljava/lang/reflect/Type;", "e", "()Ljava/util/List;", "parameterTypes", PhoneLaunchActivity.TAG, "erasedParameterTypes", "g", "defaultValues", "()Ljava/lang/Void;", "member", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "CallMode", "Origin", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class AnnotationConstructorCaller implements Caller {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Class<?> jClass;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<String> parameterNames;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CallMode callMode;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Method> methods;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<Type> parameterTypes;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<Class<?>> erasedParameterTypes;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<Object> defaultValues;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AnnotationConstructorCaller.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CallMode {

        /* renamed from: d */
        public static final CallMode f160605d = new CallMode("CALL_BY_NAME", 0);

        /* renamed from: e */
        public static final CallMode f160606e = new CallMode("POSITIONAL_CALL", 1);

        /* renamed from: f */
        public static final /* synthetic */ CallMode[] f160607f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f160608g;

        static {
            CallMode[] callModeArrM124410a = m124410a();
            f160607f = callModeArrM124410a;
            f160608g = EnumEntriesKt.m123683a(callModeArrM124410a);
        }

        public CallMode(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ CallMode[] m124410a() {
            return new CallMode[]{f160605d, f160606e};
        }

        public static CallMode valueOf(String str) {
            return (CallMode) Enum.valueOf(CallMode.class, str);
        }

        public static CallMode[] values() {
            return (CallMode[]) f160607f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AnnotationConstructorCaller.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Origin {

        /* renamed from: d */
        public static final Origin f160609d = new Origin("JAVA", 0);

        /* renamed from: e */
        public static final Origin f160610e = new Origin("KOTLIN", 1);

        /* renamed from: f */
        public static final /* synthetic */ Origin[] f160611f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f160612g;

        static {
            Origin[] originArrM124411a = m124411a();
            f160611f = originArrM124411a;
            f160612g = EnumEntriesKt.m123683a(originArrM124411a);
        }

        public Origin(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ Origin[] m124411a() {
            return new Origin[]{f160609d, f160610e};
        }

        public static Origin valueOf(String str) {
            return (Origin) Enum.valueOf(Origin.class, str);
        }

        public static Origin[] values() {
            return (Origin[]) f160611f.clone();
        }
    }

    public AnnotationConstructorCaller(@NotNull Class<?> jClass, @NotNull List<String> parameterNames, @NotNull CallMode callMode, @NotNull Origin origin, @NotNull List<Method> methods) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(parameterNames, "parameterNames");
        Intrinsics.checkNotNullParameter(callMode, "callMode");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(methods, "methods");
        this.jClass = jClass;
        this.parameterNames = parameterNames;
        this.callMode = callMode;
        this.methods = methods;
        List<Method> list = methods;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Method) it.next()).getGenericReturnType());
        }
        this.parameterTypes = arrayList;
        List<Method> list2 = this.methods;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            Class<?> returnType = ((Method) it4.next()).getReturnType();
            Intrinsics.m123812g(returnType);
            Class<?> clsM125372k = ReflectClassUtilKt.m125372k(returnType);
            if (clsM125372k != null) {
                returnType = clsM125372k;
            }
            arrayList2.add(returnType);
        }
        this.erasedParameterTypes = arrayList2;
        List<Method> list3 = this.methods;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
        Iterator<T> it5 = list3.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((Method) it5.next()).getDefaultValue());
        }
        this.defaultValues = arrayList3;
        if (this.callMode == CallMode.f160606e && origin == Origin.f160609d && !CollectionsKt.m123316S0(this.parameterNames, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Member mo124406a() {
        return (Member) m124409d();
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    @NotNull
    /* renamed from: b */
    public List<Type> mo124407b() {
        return this.parameterTypes;
    }

    /* renamed from: c */
    public void m124408c(@NotNull Object[] objArr) {
        Caller.DefaultImpls.m124429a(this, objArr);
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Object call(@NotNull Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        m124408c(args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            Object obj = args[i14];
            int i16 = i15 + 1;
            Object objM124428q = (obj == null && this.callMode == CallMode.f160605d) ? this.defaultValues.get(i15) : AnnotationConstructorCallerKt.m124428q(obj, this.erasedParameterTypes.get(i15));
            if (objM124428q == null) {
                AnnotationConstructorCallerKt.m124427p(i15, this.parameterNames.get(i15), this.erasedParameterTypes.get(i15));
                throw null;
            }
            arrayList.add(objM124428q);
            i14++;
            i15 = i16;
        }
        return AnnotationConstructorCallerKt.m124418g(this.jClass, C41077t.m123602v(CollectionsKt.m123299B1(this.parameterNames, arrayList)), this.methods);
    }

    /* renamed from: d */
    public Void m124409d() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    @NotNull
    public Type getReturnType() {
        return this.jClass;
    }

    public /* synthetic */ AnnotationConstructorCaller(Class cls, List list, CallMode callMode, Origin origin, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        List list3;
        if ((i14 & 16) != 0) {
            List list4 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator it = list4.iterator();
            while (it.hasNext()) {
                arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
            }
            list3 = arrayList;
        } else {
            list3 = list2;
        }
        this(cls, list, callMode, origin, list3);
    }
}
