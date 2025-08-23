package yq3;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import org.json.JSONArray;

/* renamed from: yq3.d */
/* loaded from: classes11.dex */
public class C85957d extends RecyclerView.AbstractC4670h<a> {

    /* renamed from: d */
    public final Context f354522d;

    /* renamed from: e */
    public final JSONArray f354523e;

    /* renamed from: f */
    public final String f354524f;

    /* renamed from: yq3.d$a */
    public static class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        public final TextView f354525d;

        /* renamed from: e */
        public final RelativeLayout f354526e;

        /* renamed from: f */
        public final View f354527f;

        public a(View view) {
            super(view);
            this.f354525d = (TextView) view.findViewById(C19617R.id.iab_illustration_purpose_item);
            this.f354526e = (RelativeLayout) view.findViewById(C19617R.id.iab_illustration_item_header);
            this.f354527f = view.findViewById(C19617R.id.iab_illustration_purpose_item_divider);
        }
    }

    public C85957d(@NonNull Context context, @NonNull JSONArray jSONArray, @NonNull String str) {
        this.f354522d = context;
        this.f354523e = jSONArray;
        this.f354524f = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.f354523e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        a aVar = (a) abstractC4667e0;
        aVar.setIsRecyclable(false);
        if (i14 == 0) {
            try {
                aVar.f354527f.setVisibility(8);
            } catch (Exception e14) {
                OTLogger.m55341a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e14.getMessage());
                return;
            }
        }
        aVar.f354526e.setVisibility(0);
        new C19638j().m55611l(this.f354522d, aVar.f354525d, this.f354523e.getString(i14));
        aVar.f354525d.setTextColor(Color.parseColor(this.f354524f));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C19617R.layout.ot_iab_illustration_details_purpose_tv_item, viewGroup, false));
    }
}
