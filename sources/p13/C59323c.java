package p13;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.ProgressBarField;
import o03.Validations;
import org.jetbrains.annotations.NotNull;
import r13.ValidationsListViewModel;
import s13.InterfaceC67050b;
import s13.PasswordInputViewModel;
import sb3.EnumC68186k;
import t13.ProgressBarViewModel;
import w13.AbstractC78679h;
import w13.C78680i;
import y13.C84662a;
import y13.C84666e;
import z13.C86531i;

/* compiled from: PasswordStrengthViewModel.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u0002BW\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010\u0017J\u000f\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0015H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u00152\b\b\u0002\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\b\b\u0002\u0010)\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0015H\u0002¢\u0006\u0004\b,\u0010\u0017J\u0017\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u001c2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00108R,\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00109R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010>\u001a\u0004\b:\u0010?R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0010\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010@\u001a\u0004\bC\u0010BR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010DR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010JR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00150K8\u0006¢\u0006\f\n\u0004\b*\u0010L\u001a\u0004\bM\u0010N¨\u0006P"}, m122960d2 = {"Lp13/c;", "Lp13/a;", "", "Ls13/b;", "Ly13/a;", "commonWordsReader", "Lkotlin/Function1;", "", "", "inputsResolver", "Lt13/b;", "progressBar", "Ls13/c;", "passwordInput", "Lr13/b;", "includeValidationsList", "excludeValidationsList", "Ly13/e;", "resourceHelper", "<init>", "(Ly13/a;Lkotlin/jvm/functions/Function1;Lt13/b;Ls13/c;Lr13/b;Lr13/b;Ly13/e;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", PhoneLaunchActivity.TAG, "()Ljava/lang/String;", "b", "newValue", "", "r", "(Ljava/lang/String;)V", "q", "d", "()V", "hasFocus", "e", "(Z)V", "isAccessibilityEnabled", "g", "(Z)Z", "inlineErrors", "announceNewlySatisfiedItem", "j", "(ZZ)Z", "i", "Lw13/h$a;", "evaluation", "k", "(Lw13/h$a;)Ljava/lang/String;", "", "validationsCounter", "s", "(I)V", "", "n", "(I)F", "Ly13/a;", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt13/b;", "o", "()Lt13/b;", "Ls13/c;", "()Ls13/c;", "Lr13/b;", "m", "()Lr13/b;", "l", "Ly13/e;", "", "Lo03/ab;", "h", "Ljava/util/Set;", "lastValidSet", "Z", "Ln0/i1;", "Ln0/i1;", "p", "()Ln0/i1;", "visibility", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p13.c */
/* loaded from: classes3.dex */
public final class C59323c implements InterfaceC59321a, InterfaceC67050b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C84662a commonWordsReader;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<String>, List<String>> inputsResolver;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ProgressBarViewModel progressBar;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final PasswordInputViewModel passwordInput;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ValidationsListViewModel includeValidationsList;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ValidationsListViewModel excludeValidationsList;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C84666e resourceHelper;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Set<Validations> lastValidSet;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean inlineErrors;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> visibility;

    /* JADX WARN: Multi-variable type inference failed */
    public C59323c(@NotNull C84662a commonWordsReader, @NotNull Function1<? super List<String>, ? extends List<String>> inputsResolver, @NotNull ProgressBarViewModel progressBar, @NotNull PasswordInputViewModel passwordInput, @NotNull ValidationsListViewModel includeValidationsList, @NotNull ValidationsListViewModel excludeValidationsList, @NotNull C84666e resourceHelper) {
        Intrinsics.checkNotNullParameter(commonWordsReader, "commonWordsReader");
        Intrinsics.checkNotNullParameter(inputsResolver, "inputsResolver");
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        Intrinsics.checkNotNullParameter(passwordInput, "passwordInput");
        Intrinsics.checkNotNullParameter(includeValidationsList, "includeValidationsList");
        Intrinsics.checkNotNullParameter(excludeValidationsList, "excludeValidationsList");
        Intrinsics.checkNotNullParameter(resourceHelper, "resourceHelper");
        this.commonWordsReader = commonWordsReader;
        this.inputsResolver = inputsResolver;
        this.progressBar = progressBar;
        this.passwordInput = passwordInput;
        this.includeValidationsList = includeValidationsList;
        this.excludeValidationsList = excludeValidationsList;
        this.resourceHelper = resourceHelper;
        this.lastValidSet = new LinkedHashSet();
        this.visibility = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: h */
    public static /* synthetic */ boolean m185542h(C59323c c59323c, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return c59323c.m185545g(z14);
    }

    @Override // p13.InterfaceC59321a
    /* renamed from: a */
    public boolean mo185535a() {
        return m185542h(this, false, 1, null);
    }

    @Override // p13.InterfaceC59321a
    @NotNull
    /* renamed from: b */
    public String mo185536b() {
        return getPasswordInput().m210210g().getValue();
    }

    @Override // s13.InterfaceC67050b
    @NotNull
    /* renamed from: c, reason: from getter */
    public PasswordInputViewModel getPasswordInput() {
        return this.passwordInput;
    }

    @Override // p13.InterfaceC59321a
    /* renamed from: d */
    public void mo185537d() {
        this.inlineErrors = true;
    }

    @Override // s13.InterfaceC67050b
    /* renamed from: e */
    public void mo185544e(boolean hasFocus) {
        if (this.visibility.getValue().booleanValue()) {
            return;
        }
        this.visibility.setValue(Boolean.valueOf(hasFocus));
    }

    @Override // p13.InterfaceC59321a
    @NotNull
    /* renamed from: f */
    public String mo185538f() {
        return getPasswordInput().getEgdsInputId();
    }

    /* renamed from: g */
    public final boolean m185545g(boolean isAccessibilityEnabled) {
        if (getPasswordInput().m210210g().getValue().length() == 0) {
            getPasswordInput().m210208e().setValue(new String());
            m185547j(true, isAccessibilityEnabled);
            return false;
        }
        if (m185546i()) {
            return m185547j(this.inlineErrors, isAccessibilityEnabled);
        }
        m185547j(false, isAccessibilityEnabled);
        return false;
    }

    /* renamed from: i */
    public final boolean m185546i() {
        String strM266444c = this.commonWordsReader.m266444c();
        Iterator<Validations> it = getExcludeValidationsList().m197948b().getValue().keySet().iterator();
        boolean z14 = true;
        String errorMessage = null;
        while (it.hasNext()) {
            AbstractC78679h abstractC78679hM247032a = C78680i.m247032a(it.next(), getPasswordInput().m210210g().getValue(), strM266444c, this.inputsResolver);
            if (!Intrinsics.m123810e(abstractC78679hM247032a, AbstractC78679h.b.f322605a)) {
                if (errorMessage == null) {
                    Intrinsics.m123813h(abstractC78679hM247032a, "null cannot be cast to non-null type com.eg.universal_login.ui.common.validation.ValidationResult.NotValid");
                    errorMessage = ((AbstractC78679h.a) abstractC78679hM247032a).getErrorMessage();
                }
                z14 = false;
            }
        }
        getPasswordInput().m210208e().setValue(errorMessage);
        return z14;
    }

    /* renamed from: j */
    public final boolean m185547j(boolean inlineErrors, boolean announceNewlySatisfiedItem) {
        HashMap map = new HashMap();
        boolean z14 = true;
        String strM185548k = null;
        int i14 = 0;
        for (Validations validations : getIncludeValidationsList().m197948b().getValue().keySet()) {
            AbstractC78679h abstractC78679hM247033b = C78680i.m247033b(validations, getPasswordInput().m210210g().getValue(), null, null, 6, null);
            map.put(validations, abstractC78679hM247033b);
            if (Intrinsics.m123810e(abstractC78679hM247033b, AbstractC78679h.b.f322605a)) {
                if (!this.lastValidSet.contains(validations) && announceNewlySatisfiedItem) {
                    this.resourceHelper.m266459b(C86531i.m271555a(validations));
                }
                this.lastValidSet.add(validations);
                i14++;
            } else {
                if (strM185548k == null && inlineErrors) {
                    Intrinsics.m123813h(abstractC78679hM247033b, "null cannot be cast to non-null type com.eg.universal_login.ui.common.validation.ValidationResult.NotValid");
                    strM185548k = m185548k((AbstractC78679h.a) abstractC78679hM247033b);
                }
                this.lastValidSet.remove(validations);
                z14 = false;
            }
        }
        getIncludeValidationsList().m197948b().setValue(map);
        if (inlineErrors) {
            getPasswordInput().m210208e().setValue(strM185548k);
        }
        m185556s(i14);
        return z14;
    }

    /* renamed from: k */
    public final String m185548k(AbstractC78679h.a evaluation) {
        String errorMessage = evaluation.getErrorMessage();
        if (errorMessage.length() != 0) {
            return errorMessage;
        }
        if (!this.resourceHelper.m266461d()) {
            return getPasswordInput().getDefaultErrorMessage();
        }
        String defaultAccessibilityErrorMessage = getPasswordInput().getDefaultAccessibilityErrorMessage();
        return defaultAccessibilityErrorMessage == null ? "" : defaultAccessibilityErrorMessage;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public ValidationsListViewModel getExcludeValidationsList() {
        return this.excludeValidationsList;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public ValidationsListViewModel getIncludeValidationsList() {
        return this.includeValidationsList;
    }

    /* renamed from: n */
    public final float m185551n(int validationsCounter) {
        if (validationsCounter == 0) {
            return 0.0f;
        }
        return validationsCounter / (getProgressBar().m223139d().size() - 1);
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public ProgressBarViewModel getProgressBar() {
        return this.progressBar;
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC53449i1<Boolean> m185553p() {
        return this.visibility;
    }

    /* renamed from: q */
    public boolean m185554q() {
        return this.resourceHelper.m266461d();
    }

    /* renamed from: r */
    public void m185555r(@NotNull String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        getPasswordInput().m210210g().setValue(newValue);
        m185545g(this.resourceHelper.m266461d());
    }

    /* renamed from: s */
    public final void m185556s(int validationsCounter) {
        Object next;
        getProgressBar().m223138c().setValue(Float.valueOf(m185551n(validationsCounter)));
        Iterator<T> it = getProgressBar().m223139d().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ProgressBarField.State) next).getStateField().getValidationSum() == validationsCounter) {
                    break;
                }
            }
        }
        ProgressBarField.State state = (ProgressBarField.State) next;
        if (state != null) {
            getProgressBar().m223137b().setValue(state.getStateField().getStrengthIndicator());
        }
        if (Double.compare(getProgressBar().m223138c().getValue().doubleValue(), 1.0d) == 0) {
            getProgressBar().m223141f().setValue(EnumC68186k.f272786f);
        } else {
            getProgressBar().m223141f().setValue(EnumC68186k.f272787g);
        }
    }
}
