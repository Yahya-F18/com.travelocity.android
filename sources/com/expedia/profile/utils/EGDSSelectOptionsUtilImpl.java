package com.expedia.profile.utils;

import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sb3.Option;

/* compiled from: EGDSSelectOptionsUtil.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0012\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/profile/utils/EGDSSelectOptionsUtilImpl;", "Lcom/expedia/profile/utils/EGDSSelectOptionsUtil;", "Lcom/expedia/profile/utils/InputHolder;", "inputHolder", "<init>", "(Lcom/expedia/profile/utils/InputHolder;)V", "", "egdsElementId", "optionValue", "", "storeInitialValueIfSelected", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileSelectInputOption;", UrlParamsAndKeys.optionsParam, "elementId", "Lkotlin/Pair;", "Lsb3/t;", "createOptionListAndValue", "(Ljava/util/List;Ljava/lang/String;)Lkotlin/Pair;", "Lcom/expedia/profile/utils/InputHolder;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class EGDSSelectOptionsUtilImpl implements EGDSSelectOptionsUtil {
    public static final int $stable = 8;

    @NotNull
    private final InputHolder inputHolder;

    public EGDSSelectOptionsUtilImpl(@NotNull InputHolder inputHolder) {
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        this.inputHolder = inputHolder;
    }

    private final void storeInitialValueIfSelected(String egdsElementId, String optionValue) {
        this.inputHolder.addInput(egdsElementId, optionValue);
    }

    @Override // com.expedia.profile.utils.EGDSSelectOptionsUtil
    @NotNull
    public Pair<List<Option>, Option> createOptionListAndValue(List<SDUIProfileElement.SDUIProfileSelectInputOption> options, String elementId) {
        List listM123527n;
        Option option = null;
        if (options != null) {
            List<SDUIProfileElement.SDUIProfileSelectInputOption> list = options;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (SDUIProfileElement.SDUIProfileSelectInputOption sDUIProfileSelectInputOption : list) {
                listM123527n.add(new Option(sDUIProfileSelectInputOption.getLabel(), sDUIProfileSelectInputOption.getValue()));
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        if (options != null) {
            Iterator<T> it = options.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                SDUIProfileElement.SDUIProfileSelectInputOption sDUIProfileSelectInputOption2 = (SDUIProfileElement.SDUIProfileSelectInputOption) it.next();
                Option option2 = sDUIProfileSelectInputOption2.getSelected() ? new Option(sDUIProfileSelectInputOption2.getLabel(), sDUIProfileSelectInputOption2.getValue()) : null;
                if (option2 != null) {
                    option = option2;
                    break;
                }
            }
        }
        if (option != null && elementId != null) {
            storeInitialValueIfSelected(elementId, option.getIdentifier());
        }
        return new Pair<>(listM123527n, option);
    }
}
