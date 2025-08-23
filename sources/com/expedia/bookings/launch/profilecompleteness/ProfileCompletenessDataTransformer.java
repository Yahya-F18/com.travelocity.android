package com.expedia.bookings.launch.profilecompleteness;

import bj2.ProfileCompletenessAnalyticsData;
import bj2.ProfileCompletenessData;
import com.expedia.cars.utils.ReqResponseLog;
import ge.EgdsButton;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.UniversalProfileAccountTakeOverWidgetRequestInput;
import md0.ds4;
import p222ey.ProfileCompletenessButton;
import p222ey.UniversalProfileCompletenessModuleEmailEnableAction;
import p222ey.UniversalProfileCompletenessModulePrompt;
import tm.UniversalProfileAccountTakeOverWidget;

/* compiled from: ProfileCompletenessDataTransformer.kt */
@kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDataTransformer;", "", "<init>", "()V", "Ley/u2;", "prompt", "Lbj2/a0;", "createProfileCompletenessData", "(Ley/u2;)Lbj2/a0;", "Lma/e;", "Lcy/c$c;", ReqResponseLog.KEY_RESPONSE, "transform", "(Lma/e;)Lbj2/a0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ProfileCompletenessDataTransformer {
    public static final int $stable = 0;

    private final ProfileCompletenessData createProfileCompletenessData(UniversalProfileCompletenessModulePrompt prompt) {
        String content;
        Object next;
        Object next2;
        Object next3;
        ProfileCompletenessButton profileCompletenessButton;
        ProfileCompletenessButton.Action action;
        UniversalProfileCompletenessModuleEmailEnableAction universalProfileCompletenessModuleEmailEnableAction;
        List<UniversalProfileCompletenessModuleEmailEnableAction.AccountTakeOverWidget> listM77202a;
        UniversalProfileCompletenessModuleEmailEnableAction.AccountTakeOverWidget accountTakeOverWidget;
        UniversalProfileAccountTakeOverWidget universalProfileAccountTakeOverWidget;
        UniversalProfileAccountTakeOverWidget.OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget;
        ProfileCompletenessButton profileCompletenessButton2;
        ProfileCompletenessButton.Button button;
        EgdsButton egdsButton;
        ProfileCompletenessButton profileCompletenessButton3;
        ProfileCompletenessButton.Button button2;
        EgdsButton egdsButton2;
        Iterator<T> it = prompt.m77317b().iterator();
        while (true) {
            content = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((UniversalProfileCompletenessModulePrompt.Button) next).getProfileCompletenessButton().getButton().get__typename(), ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)) {
                break;
            }
        }
        UniversalProfileCompletenessModulePrompt.Button button3 = (UniversalProfileCompletenessModulePrompt.Button) next;
        String primary = (button3 == null || (profileCompletenessButton3 = button3.getProfileCompletenessButton()) == null || (button2 = profileCompletenessButton3.getButton()) == null || (egdsButton2 = button2.getEgdsButton()) == null) ? null : egdsButton2.getPrimary();
        Iterator<T> it4 = prompt.m77317b().iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            if (Intrinsics.m123810e(((UniversalProfileCompletenessModulePrompt.Button) next2).getProfileCompletenessButton().getButton().get__typename(), ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)) {
                break;
            }
        }
        UniversalProfileCompletenessModulePrompt.Button button4 = (UniversalProfileCompletenessModulePrompt.Button) next2;
        String primary2 = (button4 == null || (profileCompletenessButton2 = button4.getProfileCompletenessButton()) == null || (button = profileCompletenessButton2.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
        Iterator<T> it5 = prompt.m77317b().iterator();
        while (true) {
            if (!it5.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it5.next();
            if (Intrinsics.m123810e(((UniversalProfileCompletenessModulePrompt.Button) next3).getProfileCompletenessButton().getAction().get__typename(), ProfileCompletenessDataTransformerKt.ACTION_TYPE)) {
                break;
            }
        }
        UniversalProfileCompletenessModulePrompt.Button button5 = (UniversalProfileCompletenessModulePrompt.Button) next3;
        if (button5 != null && (profileCompletenessButton = button5.getProfileCompletenessButton()) != null && (action = profileCompletenessButton.getAction()) != null && (universalProfileCompletenessModuleEmailEnableAction = action.getUniversalProfileCompletenessModuleEmailEnableAction()) != null && (listM77202a = universalProfileCompletenessModuleEmailEnableAction.m77202a()) != null && (accountTakeOverWidget = (UniversalProfileCompletenessModuleEmailEnableAction.AccountTakeOverWidget) CollectionsKt.firstOrNull(listM77202a)) != null && (universalProfileAccountTakeOverWidget = accountTakeOverWidget.getUniversalProfileAccountTakeOverWidget()) != null && (onUniversalProfileAccountTakeOverCsrfWidget = universalProfileAccountTakeOverWidget.getOnUniversalProfileAccountTakeOverCsrfWidget()) != null) {
            content = onUniversalProfileAccountTakeOverCsrfWidget.getContent();
        }
        return new ProfileCompletenessData(prompt.getTitle(), prompt.getSubtitle(), primary, primary2, new UniversalProfileAccountTakeOverWidgetRequestInput(AbstractC46506w0.INSTANCE.m146518b(content), ds4.f190022h), new ProfileCompletenessAnalyticsData(null, null, null, null, null, null, 63, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final bj2.ProfileCompletenessData transform(@org.jetbrains.annotations.NotNull ma.C46469e<cy.UniversalProfileCompletenessQuery.Data> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            D extends ma.u0$a r5 = r5.data
            cy.c$c r5 = (cy.UniversalProfileCompletenessQuery.Data) r5
            r0 = 0
            if (r5 == 0) goto L4e
            cy.c$d r5 = r5.getUniversalProfile()
            if (r5 == 0) goto L4e
            cy.c$b r5 = r5.getCompletenessModule()
            if (r5 == 0) goto L4e
            ey.e2 r5 = r5.getUniversalProfileCompletenessModule()
            if (r5 == 0) goto L4e
            java.util.List r5 = r5.m77006a()
            if (r5 == 0) goto L4e
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L2a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r5.next()
            r2 = r1
            ey.e2$a r2 = (p222ey.UniversalProfileCompletenessModule.Prompt) r2
            ey.u2 r2 = r2.getUniversalProfileCompletenessModulePrompt()
            md0.ku4 r2 = r2.getType()
            md0.ku4 r3 = md0.ku4.f194607i
            if (r2 != r3) goto L2a
            goto L45
        L44:
            r1 = r0
        L45:
            ey.e2$a r1 = (p222ey.UniversalProfileCompletenessModule.Prompt) r1
            if (r1 == 0) goto L4e
            ey.u2 r5 = r1.getUniversalProfileCompletenessModulePrompt()
            goto L4f
        L4e:
            r5 = r0
        L4f:
            if (r5 == 0) goto L56
            bj2.a0 r4 = r4.createProfileCompletenessData(r5)
            return r4
        L56:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformer.transform(ma.e):bj2.a0");
    }
}
