package ju1;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import ku1.InterfaceC42177a;
import ku1.InterfaceC42178b;
import lt1.C45278k;
import mu1.AbstractC53213g;
import org.jetbrains.annotations.NotNull;
import pt1.InterfaceC60961d;

/* compiled from: GroupedDateInputFieldsState.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0011\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001*B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lju1/h;", "Lju1/i;", "Lmu1/g;", "", "id", "", "Lku1/a;", "fields", "Ln0/i1;", "errorMessage", "Lpt1/d;", "fieldValidationHandler", "<init>", "(Ljava/lang/String;Ljava/util/List;Ln0/i1;Lpt1/d;)V", "u", "()Ljava/lang/String;", "", "resetState", "()V", "", Defaults.ABLY_VERSION_PARAM, "()Z", GrowthMobileProviderImpl.MESSAGE, "y", "(Ljava/lang/String;)V", "getValue", "B", "Lju1/d;", "D", "()Lju1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getId", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "Ln0/i1;", "getErrorMessage", "()Ln0/i1;", PhoneLaunchActivity.TAG, "Lpt1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpt1/d;", "g", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ju1.h */
/* loaded from: classes18.dex */
public class C38151h extends AbstractC53213g implements InterfaceC38152i {

    /* renamed from: h */
    public static final int f147595h = 8;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC42177a> fields;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> errorMessage;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC60961d fieldValidationHandler;

    public /* synthetic */ C38151h(String str, List list, InterfaceC53449i1 interfaceC53449i1, InterfaceC60961d interfaceC60961d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? C41063f.m123527n() : list, (i14 & 4) != 0 ? C53513x2.m167685f(C45278k.m142997a(StringCompanionObject.f160334a), null, 2, null) : interfaceC53449i1, (i14 & 8) != 0 ? null : interfaceC60961d);
    }

    /* renamed from: C */
    public static final CharSequence m114308C(DateInputFieldState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* renamed from: B */
    public final String m114309B() {
        List<InterfaceC42177a> listMo114311d = mo114311d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo114311d) {
            if (obj instanceof DateInputFieldState) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123302E0(arrayList, AgentHeaderCreator.AGENT_DIVIDER, null, null, 0, null, new Function1() { // from class: ju1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C38151h.m114308C((DateInputFieldState) obj2);
            }
        }, 30, null);
    }

    /* renamed from: D */
    public final DateInputFieldState m114310D() {
        Object next;
        List<InterfaceC42177a> listMo114311d = mo114311d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo114311d) {
            if (obj instanceof DateInputFieldState) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DateInputFieldState) next).mo114300u() != null) {
                break;
            }
        }
        return (DateInputFieldState) next;
    }

    @Override // mu1.InterfaceC53211e
    /* renamed from: a, reason: from getter */
    public InterfaceC60961d getFieldValidationHandler() {
        return this.fieldValidationHandler;
    }

    @Override // lu1.InterfaceC45403b
    @NotNull
    /* renamed from: d */
    public List<InterfaceC42177a> mo114311d() {
        return this.fields;
    }

    @Override // lu1.InterfaceC45403b
    @NotNull
    public InterfaceC53449i1<String> getErrorMessage() {
        return this.errorMessage;
    }

    @Override // ku1.InterfaceC42177a
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // ku1.InterfaceC42180d
    @NotNull
    public String getValue() {
        Object objM122974b;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(LocalDate.parse(m114309B(), DateTimeFormatter.ofPattern("M/d/yyyy")).toString());
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (Result.m122977e(objM122974b) != null) {
            objM122974b = C45278k.m142997a(StringCompanionObject.f160334a);
        }
        return (String) objM122974b;
    }

    @Override // ku1.InterfaceC42178b
    public void resetState() {
        getErrorMessage().setValue(C45278k.m142997a(StringCompanionObject.f160334a));
        List<InterfaceC42177a> listMo114311d = mo114311d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo114311d) {
            if (obj instanceof InterfaceC42178b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC42178b) it.next()).resetState();
        }
    }

    @Override // mu1.AbstractC53213g
    /* renamed from: u */
    public String mo114300u() {
        DateInputFieldState dateInputFieldStateM114310D = m114310D();
        String strMo114300u = dateInputFieldStateM114310D != null ? dateInputFieldStateM114310D.mo114300u() : null;
        if (strMo114300u != null) {
            return strMo114300u;
        }
        InterfaceC60961d fieldValidationHandler = getFieldValidationHandler();
        if (fieldValidationHandler != null) {
            return fieldValidationHandler.mo190400f(m114309B());
        }
        return null;
    }

    @Override // mu1.AbstractC53213g
    /* renamed from: v */
    public boolean mo114285v() {
        List<InterfaceC42177a> listMo114311d = mo114311d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo114311d) {
            if (obj instanceof InterfaceC38148e) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!StringsKt.m130339n0(((InterfaceC38148e) it.next()).getValue())) {
                return false;
            }
        }
        return true;
    }

    @Override // mu1.AbstractC53213g
    /* renamed from: y */
    public void mo114312y(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.mo114312y(message);
        String str = !StringsKt.m130339n0(message) ? " " : "";
        List<InterfaceC42177a> listMo114311d = mo114311d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo114311d) {
            if (obj instanceof InterfaceC38148e) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC38148e) it.next()).getErrorMessage().setValue(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C38151h(@NotNull String id4, @NotNull List<? extends InterfaceC42177a> fields, @NotNull InterfaceC53449i1<String> errorMessage, InterfaceC60961d interfaceC60961d) {
        super(errorMessage);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.id = id4;
        this.fields = fields;
        this.errorMessage = errorMessage;
        this.fieldValidationHandler = interfaceC60961d;
    }
}
