package com.example.a207542_limingsong_norizal_project1.navigation

/**
 * All navigation routes for Project 1 (five destinations).
 *
 *  home            Screen 1 - dashboard
 *  add             Screen 2 - form input
 *  impact          Screen 3 - calculation / processing
 *  entry/{entryId} Screen 4 - item detail (route argument)
 *  entries         Screen 5 - summary list
 */
object Routes {
    const val HOME = "home"
    const val ADD = "add"
    const val IMPACT = "impact"
    const val ENTRIES = "entries"


    const val DETAIL = "entry/{entryId}"


    const val ENTRY_ID = "entryId"

    /** Builds a concrete detail route, e.g. entry/3. */
    fun detail(entryId: Long): String = "entry/$entryId"
}
