package rz1;

import bo.DirectFeedbackPageFragment;
import bo.DirectFeedbackTextArea;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsRadioGroup;
import ie.EgdsInputValidation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p746xn.DirectFeedbackMultiSelectGroup;
import p746xn.DirectFeedbackRadioGroup;
import p816zn.DirectFeedbackInputField;
import tn.DirectFeedbackPromptQuery;

/* compiled from: FragmentExtensions.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\u0003\u001a\u001b\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0012*\u00020\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lbo/a$d;", "", "g", "(Lbo/a$d;)Z", "i", "j", PhoneLaunchActivity.TAG, "e", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lbo/a$d;)Ljava/lang/String;", "b", "h", "", "Lie/g;", "d", "(Lbo/a$d;)Ljava/util/List;", "Ltn/a$e;", "Ltn/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltn/a$e;)Ltn/a$f;", "arkoseChallenge", "direct-feedback_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rz1.a */
/* loaded from: classes18.dex */
public final class C66880a {
    /* renamed from: a */
    public static final DirectFeedbackPromptQuery.OnArkoseChallenge m209661a(@NotNull DirectFeedbackPromptQuery.DirectFeedbackPromptById directFeedbackPromptById) {
        Object next;
        DirectFeedbackPromptQuery.Action action;
        Intrinsics.checkNotNullParameter(directFeedbackPromptById, "<this>");
        Iterator<T> it = directFeedbackPromptById.m232596a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DirectFeedbackPromptQuery.Challenge) next).getAction().getOnArkoseChallenge() != null) {
                break;
            }
        }
        DirectFeedbackPromptQuery.Challenge challenge = (DirectFeedbackPromptQuery.Challenge) next;
        if (challenge == null || (action = challenge.getAction()) == null) {
            return null;
        }
        return action.getOnArkoseChallenge();
    }

    @NotNull
    /* renamed from: b */
    public static final String m209662b(@NotNull DirectFeedbackPageFragment.Element element) {
        EgdsRadioGroup egdsRadioGroup;
        Intrinsics.checkNotNullParameter(element, "<this>");
        DirectFeedbackTextArea directFeedbackTextArea = element.getDirectFeedbackTextArea();
        if (directFeedbackTextArea != null) {
            String value = directFeedbackTextArea.getValue();
            return value == null ? "" : value;
        }
        DirectFeedbackInputField directFeedbackInputField = element.getDirectFeedbackInputField();
        if (directFeedbackInputField != null) {
            String value2 = directFeedbackInputField.getValue();
            return value2 == null ? "" : value2;
        }
        DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup = element.getDirectFeedbackMultiSelectGroup();
        if (directFeedbackMultiSelectGroup != null) {
            String selected = directFeedbackMultiSelectGroup.getSelected();
            return selected == null ? "" : selected;
        }
        DirectFeedbackRadioGroup directFeedbackRadioGroup = element.getDirectFeedbackRadioGroup();
        String selected2 = (directFeedbackRadioGroup == null || (egdsRadioGroup = directFeedbackRadioGroup.getEgdsRadioGroup()) == null) ? null : egdsRadioGroup.getSelected();
        return selected2 == null ? "" : selected2;
    }

    @NotNull
    /* renamed from: c */
    public static final String m209663c(@NotNull DirectFeedbackPageFragment.Element element) {
        EgdsRadioGroup egdsRadioGroup;
        Intrinsics.checkNotNullParameter(element, "<this>");
        DirectFeedbackTextArea directFeedbackTextArea = element.getDirectFeedbackTextArea();
        if (directFeedbackTextArea != null) {
            String name = directFeedbackTextArea.getName();
            return name == null ? "" : name;
        }
        DirectFeedbackInputField directFeedbackInputField = element.getDirectFeedbackInputField();
        if (directFeedbackInputField != null) {
            String name2 = directFeedbackInputField.getName();
            return name2 == null ? "" : name2;
        }
        DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup = element.getDirectFeedbackMultiSelectGroup();
        if (directFeedbackMultiSelectGroup != null) {
            return directFeedbackMultiSelectGroup.getGroupName();
        }
        DirectFeedbackRadioGroup directFeedbackRadioGroup = element.getDirectFeedbackRadioGroup();
        String groupName = (directFeedbackRadioGroup == null || (egdsRadioGroup = directFeedbackRadioGroup.getEgdsRadioGroup()) == null) ? null : egdsRadioGroup.getGroupName();
        return groupName == null ? "" : groupName;
    }

    /* renamed from: d */
    public static final List<EgdsInputValidation> m209664d(@NotNull DirectFeedbackPageFragment.Element element) {
        List<DirectFeedbackInputField.Validation> listM277121l;
        Intrinsics.checkNotNullParameter(element, "<this>");
        DirectFeedbackTextArea directFeedbackTextArea = element.getDirectFeedbackTextArea();
        if (directFeedbackTextArea != null) {
            List<DirectFeedbackTextArea.Validation> listM29251n = directFeedbackTextArea.m29251n();
            if (listM29251n == null) {
                return null;
            }
            List<DirectFeedbackTextArea.Validation> list = listM29251n;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((DirectFeedbackTextArea.Validation) it.next()).getEgdsInputValidation());
            }
            return arrayList;
        }
        DirectFeedbackInputField directFeedbackInputField = element.getDirectFeedbackInputField();
        if (directFeedbackInputField == null || (listM277121l = directFeedbackInputField.m277121l()) == null) {
            return null;
        }
        List<DirectFeedbackInputField.Validation> list2 = listM277121l;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((DirectFeedbackInputField.Validation) it4.next()).getEgdsInputValidation());
        }
        return arrayList2;
    }

    /* renamed from: e */
    public static final boolean m209665e(@NotNull DirectFeedbackPageFragment.Element element) {
        Intrinsics.checkNotNullParameter(element, "<this>");
        return m209667g(element) || m209669i(element) || m209670j(element) || m209666f(element);
    }

    /* renamed from: f */
    public static final boolean m209666f(@NotNull DirectFeedbackPageFragment.Element element) {
        Intrinsics.checkNotNullParameter(element, "<this>");
        return element.getDirectFeedbackMultiSelectGroup() != null;
    }

    /* renamed from: g */
    public static final boolean m209667g(@NotNull DirectFeedbackPageFragment.Element element) {
        Intrinsics.checkNotNullParameter(element, "<this>");
        return element.getDirectFeedbackRadioGroup() != null;
    }

    /* renamed from: h */
    public static final boolean m209668h(@NotNull DirectFeedbackPageFragment.Element element) {
        Intrinsics.checkNotNullParameter(element, "<this>");
        DirectFeedbackTextArea directFeedbackTextArea = element.getDirectFeedbackTextArea();
        if (directFeedbackTextArea != null) {
            return Intrinsics.m123810e(directFeedbackTextArea.getRequired(), Boolean.TRUE);
        }
        DirectFeedbackInputField directFeedbackInputField = element.getDirectFeedbackInputField();
        if (directFeedbackInputField != null) {
            return Intrinsics.m123810e(directFeedbackInputField.getRequired(), Boolean.TRUE);
        }
        DirectFeedbackRadioGroup directFeedbackRadioGroup = element.getDirectFeedbackRadioGroup();
        if (directFeedbackRadioGroup != null) {
            return Intrinsics.m123810e(directFeedbackRadioGroup.getRequired(), Boolean.TRUE);
        }
        DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup = element.getDirectFeedbackMultiSelectGroup();
        if (directFeedbackMultiSelectGroup != null) {
            return Intrinsics.m123810e(directFeedbackMultiSelectGroup.getRequired(), Boolean.TRUE);
        }
        return false;
    }

    /* renamed from: i */
    public static final boolean m209669i(@NotNull DirectFeedbackPageFragment.Element element) {
        Intrinsics.checkNotNullParameter(element, "<this>");
        return element.getDirectFeedbackTextArea() != null;
    }

    /* renamed from: j */
    public static final boolean m209670j(@NotNull DirectFeedbackPageFragment.Element element) {
        Intrinsics.checkNotNullParameter(element, "<this>");
        return element.getDirectFeedbackInputField() != null;
    }
}
