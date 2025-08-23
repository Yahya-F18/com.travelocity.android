package com.expedia.creditcard;

import com.expedia.creditcard.CreditCardDestination;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC33731g0;
import kotlin.C33728f;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardDestination.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u001a2\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB;\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0013\u001a\u00020\u00022.\u0010\u0012\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00110\u0010\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R$\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\f\u0082\u0001\u0003\u001e\u001f ¨\u0006!"}, m122960d2 = {"Lcom/expedia/creditcard/CreditCardDestination;", "", "", "baseRoute", "", "requiredArgs", "", "Li7/g0;", "optionalArgs", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "composableRoute", "()Ljava/lang/String;", "Li7/f;", Condition.JSON_PROPERTY_ARGUMENTS, "()Ljava/util/List;", "", "Lkotlin/Pair;", "args", "navigationRoute", "([Lkotlin/Pair;)Ljava/lang/String;", "Ljava/lang/String;", "Ljava/util/List;", "Ljava/util/Map;", PlaceTypes.ROUTE, "getRoute", "Args", "Prefill", "ConfirmIdentity", "ApplicationForm", "Lcom/expedia/creditcard/CreditCardDestination$ApplicationForm;", "Lcom/expedia/creditcard/CreditCardDestination$ConfirmIdentity;", "Lcom/expedia/creditcard/CreditCardDestination$Prefill;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class CreditCardDestination {

    @NotNull
    public static final String PHONE_NUMBER = "phone_number";

    @NotNull
    public static final String PREFILL_DATA = "prefill_data";

    @NotNull
    private final String baseRoute;

    @NotNull
    private final Map<String, AbstractC33731g0<?>> optionalArgs;

    @NotNull
    private final List<String> requiredArgs;

    @NotNull
    private final String route;
    public static final int $stable = 8;

    /* compiled from: CreditCardDestination.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/creditcard/CreditCardDestination$ApplicationForm;", "Lcom/expedia/creditcard/CreditCardDestination;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ApplicationForm extends CreditCardDestination {
        public static final int $stable = 0;

        @NotNull
        public static final ApplicationForm INSTANCE = new ApplicationForm();

        private ApplicationForm() {
            super("application_form", null, C41076s.m123584f(TuplesKt.m122991a(CreditCardDestination.PREFILL_DATA, AbstractC33731g0.f127391m)), 2, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ApplicationForm);
        }

        public int hashCode() {
            return 245427437;
        }

        @NotNull
        public String toString() {
            return "ApplicationForm";
        }
    }

    /* compiled from: CreditCardDestination.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/creditcard/CreditCardDestination$ConfirmIdentity;", "Lcom/expedia/creditcard/CreditCardDestination;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ConfirmIdentity extends CreditCardDestination {
        public static final int $stable = 0;

        @NotNull
        public static final ConfirmIdentity INSTANCE = new ConfirmIdentity();

        private ConfirmIdentity() {
            super("confirm_identity", C41062e.m123518e(CreditCardDestination.PHONE_NUMBER), null, 4, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ConfirmIdentity);
        }

        public int hashCode() {
            return -1937798569;
        }

        @NotNull
        public String toString() {
            return "ConfirmIdentity";
        }
    }

    /* compiled from: CreditCardDestination.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/creditcard/CreditCardDestination$Prefill;", "Lcom/expedia/creditcard/CreditCardDestination;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Prefill extends CreditCardDestination {
        public static final int $stable = 0;

        @NotNull
        public static final Prefill INSTANCE = new Prefill();

        private Prefill() {
            super("prefill", null, null, 6, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Prefill);
        }

        public int hashCode() {
            return 1070790239;
        }

        @NotNull
        public String toString() {
            return "Prefill";
        }
    }

    public /* synthetic */ CreditCardDestination(String str, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit arguments$lambda$4$lambda$1$lambda$0(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit arguments$lambda$4$lambda$3$lambda$2(AbstractC33731g0 abstractC33731g0, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(abstractC33731g0);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    private final String composableRoute() {
        String strE0 = CollectionsKt.m123302E0(this.requiredArgs, AgentHeaderCreator.AGENT_DIVIDER, null, null, 0, null, new Function1() { // from class: f73.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardDestination.composableRoute$lambda$9((String) obj);
            }
        }, 30, null);
        String strE02 = CollectionsKt.m123302E0(this.optionalArgs.keySet(), "&", null, null, 0, null, new Function1() { // from class: f73.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardDestination.composableRoute$lambda$10((String) obj);
            }
        }, 30, null);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.baseRoute);
        if (strE0.length() > 0) {
            sb4.append(AgentHeaderCreator.AGENT_DIVIDER + strE0);
        }
        if (strE02.length() > 0) {
            sb4.append("?" + strE02);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence composableRoute$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it + "={" + it + "}";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence composableRoute$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "{" + it + "}";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence navigationRoute$lambda$5(Map map, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(map.get(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence navigationRoute$lambda$7(Map map, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it + "=" + map.get(it);
    }

    @NotNull
    public final List<C33728f> arguments() {
        List listM123516c = C41062e.m123516c();
        Iterator<T> it = this.requiredArgs.iterator();
        while (it.hasNext()) {
            listM123516c.add(C33730g.m100094a((String) it.next(), new Function1() { // from class: f73.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CreditCardDestination.arguments$lambda$4$lambda$1$lambda$0((C33742m) obj);
                }
            }));
        }
        for (Map.Entry<String, AbstractC33731g0<?>> entry : this.optionalArgs.entrySet()) {
            String key = entry.getKey();
            final AbstractC33731g0<?> value = entry.getValue();
            listM123516c.add(C33730g.m100094a(key, new Function1() { // from class: f73.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CreditCardDestination.arguments$lambda$4$lambda$3$lambda$2(value, (C33742m) obj);
                }
            }));
        }
        return C41062e.m123514a(listM123516c);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    @NotNull
    public final String navigationRoute(@NotNull Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        final Map mapM123606z = C41077t.m123606z(args);
        String strE0 = CollectionsKt.m123302E0(this.requiredArgs, AgentHeaderCreator.AGENT_DIVIDER, null, null, 0, null, new Function1() { // from class: f73.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardDestination.navigationRoute$lambda$5(mapM123606z, (String) obj);
            }
        }, 30, null);
        Set<String> setKeySet = this.optionalArgs.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (mapM123606z.get((String) obj) != null) {
                arrayList.add(obj);
            }
        }
        String strE02 = CollectionsKt.m123302E0(arrayList, "&", null, null, 0, null, new Function1() { // from class: f73.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return CreditCardDestination.navigationRoute$lambda$7(mapM123606z, (String) obj2);
            }
        }, 30, null);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.baseRoute);
        if (strE0.length() > 0) {
            sb4.append(AgentHeaderCreator.AGENT_DIVIDER + strE0);
        }
        if (strE02.length() > 0) {
            sb4.append("?" + strE02);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CreditCardDestination(String str, List<String> list, Map<String, ? extends AbstractC33731g0<?>> map) {
        this.baseRoute = str;
        this.requiredArgs = list;
        this.optionalArgs = map;
        this.route = composableRoute();
    }

    public /* synthetic */ CreditCardDestination(String str, List list, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? C41063f.m123527n() : list, (i14 & 4) != 0 ? C41077t.m123590j() : map, null);
    }
}
