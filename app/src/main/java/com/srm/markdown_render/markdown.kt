/*
 * Copyright (c) 2026 tutosrive. All rights reserved.
 *
 * Author: tutosrive
 * GitHub: https://github.com/tutosrive
 *
 * This source code is PROPRIETARY and CONFIDENTIAL.
 * Unauthorized copying, modification, or distribution of this file,
 * via any medium, is strictly prohibited.
 *
 * This software is provided "as is", without warranty of any kind.
 * In no event shall the author be liable for any claim or damages.
 */

package com.srm.markdown_render

import android.content.Context
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import io.noties.markwon.Markwon
import io.noties.markwon.recycler.MarkwonAdapter
import org.commonmark.node.FencedCodeBlock

class markdown(val ctx: Context, view: RecyclerView) {
    private var mark: Markwon = Markwon.builder(ctx).build()
    private var adapter: MarkwonAdapter

    init {

        adapter = MarkwonAdapter
            .builderTextViewIsRoot(R.layout.adapter_default_entry)
            .include<FencedCodeBlock>(FencedCodeBlock::class.java, BlockCodeEntry(ctx))
            .build()
        view.layoutManager = LinearLayoutManager(ctx)
        view.itemAnimator = DefaultItemAnimator()
        view.adapter = adapter

    }

    fun sett(text: String) {
        this.adapter.setMarkdown(this.mark, text)
        this.adapter.notifyDataSetChanged()
    }
}